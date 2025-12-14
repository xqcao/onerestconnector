# REST Connector Deployment Guide for Camunda 8.8

## Overview
This guide will help you deploy the custom REST connector to your Camunda 8.8 installation.

## Prerequisites
- Java 21 installed
- Maven 3.6+ installed
- Camunda 8.8 Docker Compose setup running
- Camunda Modeler 5.41.0 installed

## Quick Start (Automated Deployment)

### Step 1: Build and Deploy
```bash
cd d:\try2026demo\photonrestconnector\demo
mvn clean package -DskipTests
mvn install
```

This will:
1. Compile the Java source code
2. Create the connector JAR file
3. Generate the element template JSON
4. Automatically copy files to:
   - Camunda connectors directory: `D:\try2026demo\camunda-distributions\docker-compose\versions\camunda-8.8\myconnectors\`
   - Camunda Modeler templates: `D:\camunda-modeler-5.41.0-win-x64\resources\element-templates\`

### Step 2: Restart Camunda Services
```bash
cd D:\try2026demo\camunda-distributions\docker-compose\versions\camunda-8.8
docker-compose down
docker-compose up -d
```

Wait for services to fully start (2-3 minutes).

### Step 3: Verify Installation
1. Open Camunda Modeler
2. Create a new BPMN diagram
3. Add a Service Task
4. In the properties panel, search for "REST Connector"
5. You should see "REST Connector" in the dropdown

## Manual Deployment

If automatic deployment fails, manually copy files:

### Copy JAR File
```bash
Copy from:
  d:\try2026demo\photonrestconnector\demo\target\rest-connector-0.0.1-SNAPSHOT.jar

To:
  D:\try2026demo\camunda-distributions\docker-compose\versions\camunda-8.8\myconnectors\
```

### Copy Element Template
```bash
Copy from:
  d:\try2026demo\photonrestconnector\demo\element-templates\rest-connector.json

To:
  D:\camunda-modeler-5.41.0-win-x64\resources\element-templates\
```

## Configuring Deployment Paths

Edit the `pom.xml` file to change deployment paths if your Camunda installation is in a different location.

Find this section:
```xml
<outputDirectory>D:\try2026demo\camunda-distributions\docker-compose\versions\camunda-8.8\myconnectors\</outputDirectory>
```

And:
```xml
<outputDirectory>D:\camunda-modeler-5.41.0-win-x64\resources\element-templates\</outputDirectory>
```

Update both paths to match your installation directories.

## File Structure in Camunda

### Connectors Directory
```
D:\try2026demo\camunda-distributions\docker-compose\versions\camunda-8.8\myconnectors\
├── rest-connector-0.0.1-SNAPSHOT.jar
└── (other connector JARs)
```

### Modeler Templates Directory
```
D:\camunda-modeler-5.41.0-win-x64\resources\element-templates\
├── rest-connector.json
└── (other template JSONs)
```

## Using the Connector in a Process

### 1. Create a Service Task
- Open your BPMN diagram in Camunda Modeler
- Add a Service Task to your process

### 2. Select the Connector Template
- In the Service Task properties panel
- Click on the "Template" dropdown
- Search for "REST Connector"
- Select "REST Connector"

### 3. Configure Properties
The connector has the following configurable properties:

| Property | Type | Required | Example |
|----------|------|----------|---------|
| URL | String | Yes | `https://jsonplaceholder.typicode.com/users/1` |
| HTTP Method | Dropdown | Yes | GET, POST, PUT, DELETE |
| Headers | Text/JSON | No | `{"Authorization": "Bearer token"}` |
| Payload | Text/JSON | No | `{"name": "John", "email": "john@example.com"}` |

### 4. Map Response Variables
In the "Output mapping" section:

**Result Variable** (recommended):
```
restResponse
```

**Result Expression** (advanced):
```
{
  "statusCode": response.statusCode,
  "body": response.responseBody | fromJson(),
  "headers": response.responseHeaders
}
```

## Common Use Cases

### Case 1: Fetch User Data
```
URL: https://jsonplaceholder.typicode.com/users/1
Method: GET
Headers: {
  "Accept": "application/json"
}
```

### Case 2: Create New Record
```
URL: https://jsonplaceholder.typicode.com/posts
Method: POST
Headers: {
  "Content-Type": "application/json"
}
Payload: {
  "userId": 1,
  "title": "New Post",
  "body": "Post content"
}
```

### Case 3: Update Record
```
URL: https://jsonplaceholder.typicode.com/posts/1
Method: PUT
Headers: {
  "Content-Type": "application/json"
}
Payload: {
  "userId": 1,
  "title": "Updated Title",
  "body": "Updated content"
}
```

### Case 4: Delete Record
```
URL: https://jsonplaceholder.typicode.com/posts/1
Method: DELETE
Headers: {
  "Accept": "application/json"
}
```

## Testing the Connector

### Option 1: Use Sample Requests
Located in: `d:\try2026demo\photonrestconnector\demo\samples\`

- `get-example.json` - GET request
- `post-example.json` - POST request
- `put-example.json` - PUT request
- `delete-example.json` - DELETE request
- `response-example.json` - Response format

### Option 2: Run Unit Tests
```bash
mvn test
```

### Option 3: Test in Camunda
1. Deploy a process with the REST Connector
2. Start a process instance
3. Check the process variables in Camunda Operate

## Troubleshooting

### Issue: Connector not appearing in Modeler

**Solution:**
1. Verify `rest-connector.json` exists in the element-templates directory
2. Restart Camunda Modeler
3. Check file permissions on the template file

### Issue: Connector loads but throws errors

**Check:**
1. Is the URL correct and accessible?
2. Are the headers formatted as valid JSON?
3. For POST/PUT, is the payload valid JSON?
4. Check Camunda logs: `docker logs <container-name>`

### Issue: Response not captured in process variables

**Solution:**
1. In service task properties, set "Result variable"
2. Or use a "Result expression" to map the response
3. Ensure the expression syntax is correct

### Issue: HTTP 401 (Unauthorized) errors

**Solution:**
1. Verify your API credentials
2. Check if Authorization header is correctly formatted
3. Ensure token hasn't expired
4. Add token to headers: `{"Authorization": "Bearer YOUR_TOKEN"}`

### Issue: HTTP 404 (Not Found) errors

**Solution:**
1. Verify the API endpoint URL is correct
2. Check if the resource exists
3. For path parameters, use FEEL expressions: `=url + "/" + variable`

### Issue: Connection timeout errors

**Solution:**
1. Check if the API server is accessible from your network
2. Verify firewall rules
3. Try increasing timeout values if available
4. Check if proxy is required

## Viewing Connector Logs

To see connector execution logs:

```bash
# Get Camunda container ID
docker ps | findstr camunda

# View logs
docker logs <container-id> -f --tail 100
```

Look for entries mentioning "RestConnectorFunction" or the URL being called.

## Updating the Connector

### If you modify the connector code:

1. Edit the Java source files in `src/main/java/com/example/demo/`
2. Rebuild: `mvn clean package -DskipTests`
3. Reinstall: `mvn install`
4. Restart Camunda services

### If you only update element template properties:

1. Modify `RestConnectorRequest.java` or `RestConnectorResponse.java`
2. Rebuild: `mvn clean package -DskipTests`
3. Reinstall: `mvn install`
4. Restart Camunda Modeler

## Performance Considerations

- **Timeout**: Default HTTP timeout is 30 seconds. Increase if needed by modifying the HTTP client configuration
- **Large Payloads**: For large JSON responses, consider streaming or pagination
- **Rate Limiting**: If API has rate limits, use retries with backoff

## Security Best Practices

1. **Never hardcode credentials** in process definitions
2. **Use environment variables** for sensitive data
3. **Validate input** before sending to external APIs
4. **Use HTTPS** for all API calls
5. **Implement error handling** for failed requests
6. **Log sensitive information carefully** - avoid logging full request/response bodies

## Next Steps

1. Deploy your processes to Camunda
2. Monitor process execution in Camunda Operate
3. Review connector logs for any issues
4. Test with your actual APIs
5. Set up proper error handling and retries

## Support Resources

- [Camunda Connectors Documentation](https://docs.camunda.io/docs/components/connectors/)
- [REST API Best Practices](https://restfulapi.net/)
- [HTTP Status Codes Reference](https://httpwg.org/specs/rfc7231.html#status.codes)

## Version Information

- **Connector Version**: 0.0.1-SNAPSHOT
- **Camunda Version**: 8.8.2
- **Java Version**: 21
- **HTTP Client**: Apache HttpClient 5.3.1
