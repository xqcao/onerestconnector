# Custom REST Connector for Camunda 8.8

This is a custom REST connector for Camunda 8.8 that enables CRUD (Create, Read, Update, Delete) operations through REST API calls.

## Features

- **HTTP Methods Support**: GET, POST, PUT, DELETE
- **Custom Headers**: Set authorization, content-type, and other headers
- **JSON Payload**: Send JSON data for POST/PUT operations
- **Response Handling**: Capture status code, response body, and headers
- **Error Handling**: Integrated with Camunda error handling mechanisms

## Project Structure

```
├── src/main/java/com/example/demo/
│   ├── RestConnectorFunction.java       # Main connector implementation
│   ├── RestConnectorRequest.java        # Request model with properties
│   └── RestConnectorResponse.java       # Response model
├── element-templates/
│   └── rest-connector.json              # Element template for Camunda Modeler
├── samples/
│   ├── get-example.json                 # GET request example
│   ├── post-example.json                # POST request example
│   ├── put-example.json                 # PUT request example
│   ├── delete-example.json              # DELETE request example
│   └── response-example.json            # Response example
└── pom.xml                              # Maven configuration
```

## Building

### Prerequisites
- Java 21
- Maven 3.6+

### Build JAR
```bash
mvn clean package -DskipTests
```

The JAR file will be created at:
```
target/rest-connector-0.0.1-SNAPSHOT.jar
```

### Auto-copy to Camunda
The pom.xml is configured to automatically copy the JAR to your Camunda docker-compose connectors directory and the element template to Camunda Modeler.

## Configuration in pom.xml

The build is configured to copy files to:
- **JAR**: `D:\try2026demo\camunda-distributions\docker-compose\versions\camunda-8.8\myconnectors\`
- **Template**: `D:\camunda-modeler-5.41.0-win-x64\resources\element-templates\`

Update these paths if your Camunda installation is in a different location.

## Usage in Camunda Modeler

1. Open Camunda Modeler
2. Create a new BPMN 2.0 diagram
3. Add a Service Task
4. In the properties panel, search for "REST Connector"
5. Select the connector template
6. Configure the properties:
   - **URL**: The REST API endpoint
   - **Method**: GET, POST, PUT, or DELETE
   - **Headers**: Set custom headers (JSON format)
   - **Payload**: For POST/PUT requests, provide JSON payload

## Request Properties

| Property | Type | Required | Description |
|----------|------|----------|-------------|
| url | String | Yes | The REST API endpoint URL |
| method | String | Yes | HTTP method (GET, POST, PUT, DELETE) |
| headers | Map | No | HTTP headers as key-value pairs |
| payload | String | No | JSON payload for POST/PUT requests |

## Response Properties

| Property | Type | Description |
|----------|------|-------------|
| statusCode | int | HTTP response status code |
| responseBody | String | The response body as string |
| responseHeaders | Map | HTTP response headers |

## Example Usage

### GET Request
```json
{
  "method": "GET",
  "url": "https://api.example.com/users/1",
  "headers": {
    "Accept": "application/json",
    "Authorization": "Bearer YOUR_TOKEN"
  }
}
```

### POST Request
```json
{
  "method": "POST",
  "url": "https://api.example.com/users",
  "headers": {
    "Content-Type": "application/json",
    "Authorization": "Bearer YOUR_TOKEN"
  },
  "payload": "{\"name\": \"John Doe\", \"email\": \"john@example.com\"}"
}
```

### Update (PUT) Request
```json
{
  "method": "PUT",
  "url": "https://api.example.com/users/1",
  "headers": {
    "Content-Type": "application/json",
    "Authorization": "Bearer YOUR_TOKEN"
  },
  "payload": "{\"name\": \"Jane Doe\", \"email\": \"jane@example.com\"}"
}
```

### DELETE Request
```json
{
  "method": "DELETE",
  "url": "https://api.example.com/users/1",
  "headers": {
    "Authorization": "Bearer YOUR_TOKEN"
  }
}
```

## Response Example

```json
{
  "statusCode": 200,
  "responseBody": "{\"id\": 1, \"name\": \"John Doe\", \"email\": \"john@example.com\"}",
  "responseHeaders": {
    "Content-Type": "application/json",
    "Date": "Sun, 14 Dec 2025 17:14:23 GMT"
  }
}
```

## Using Response in Process

In Camunda, you can map the response to process variables:

### Result Expression
```
{
  "status": response.statusCode,
  "user": response.responseBody,
  "headers": response.responseHeaders
}
```

Or parse the JSON response body:
```
response.responseBody | fromJson()
```

## Error Handling

The connector supports Camunda's error handling with:
- **Error Expression**: Handle errors gracefully
- **Retries**: Configure automatic retry attempts
- **Retry Backoff**: Set delay between retries

## Dependencies

- **connector-core**: 8.8.2 - Camunda connector framework
- **httpclient5**: 5.3.1 - HTTP client for API calls
- **jackson-databind**: 2.20.0 - JSON processing

## Deployment

1. Build the project:
   ```bash
   mvn clean package -DskipTests
   ```

2. Copy the JAR to your Camunda connectors directory:
   ```
   D:\try2026demo\camunda-distributions\docker-compose\versions\camunda-8.8\myconnectors\
   ```

3. Ensure the element template is in Camunda Modeler:
   ```
   D:\camunda-modeler-5.41.0-win-x64\resources\element-templates\rest-connector.json
   ```

4. Restart Camunda services for the connector to be loaded

## Testing

Run tests with:
```bash
mvn test
```

The project includes sample tests for GET and POST operations using mock HTTP responses.

## Troubleshooting

### JAR not loaded in Camunda
- Check if the JAR file is in the correct connector directory
- Verify file permissions
- Restart Camunda services

### Element template not appearing in Modeler
- Check if the JSON file is in the element-templates directory
- Validate JSON syntax
- Restart Camunda Modeler

### Connection errors
- Verify the API URL is correct and accessible
- Check if headers (especially Authorization) are valid
- Confirm JSON payload syntax

## License

This connector is provided as-is for use with Camunda 8.8.

## Support

For issues or questions, refer to the [Camunda Connectors Documentation](https://docs.camunda.io/docs/components/connectors/)
