# REST Connector - Quick Start Guide (5 Minutes)

Get your REST Connector up and running in 5 minutes!

## Prerequisites
- Windows PowerShell
- Java 21 installed
- Maven installed
- Camunda 8.8 Docker running

## Step 1: Build the Connector (2 min)

```powershell
cd d:\try2026demo\photonrestconnector\demo
mvn clean package -DskipTests
```

**Expected Output:**
```
[INFO] BUILD SUCCESS
[INFO] Total time: ~3-4 seconds
```

✅ JAR created: `target/rest-connector-0.0.1-SNAPSHOT.jar`
✅ Template created: `element-templates/rest-connector.json`

## Step 2: Deploy to Camunda (1 min)

```powershell
mvn install
```

This automatically copies:
- JAR to: `D:\try2026demo\camunda-distributions\docker-compose\versions\camunda-8.8\myconnectors\`
- Template to: `D:\camunda-modeler-5.41.0-win-x64\resources\element-templates\`

**If paths don't match your setup**, edit `pom.xml` lines 146 and 162.

## Step 3: Restart Camunda (1 min)

```powershell
# In your Camunda directory
cd D:\try2026demo\camunda-distributions\docker-compose\versions\camunda-8.8
docker-compose down
docker-compose up -d
```

Wait 2-3 minutes for services to start.

## Step 4: Test in Camunda Modeler (1 min)

1. Open **Camunda Modeler**
2. Create a **New BPMN Diagram**
3. Add a **Service Task**
4. In Properties panel, search for **"REST Connector"**
5. Click to select it
6. Enjoy! ✅

---

## First Test: Call JSONPlaceholder API

### Create a Service Task with:

**URL:**
```
https://jsonplaceholder.typicode.com/users/1
```

**Method:**
```
GET
```

**Headers:**
```json
{"Accept": "application/json"}
```

**Result Variable:**
```
user
```

**Then add a Script Task to verify:**
```javascript
console.log("User: " + user.responseBody);
```

Deploy and run! 🚀

---

## Common CRUD Examples

### CREATE (POST)
```
URL: https://jsonplaceholder.typicode.com/posts
Method: POST
Payload: {"userId": 1, "title": "New Post", "body": "Content"}
```

### READ (GET)
```
URL: https://jsonplaceholder.typicode.com/posts/1
Method: GET
```

### UPDATE (PUT)
```
URL: https://jsonplaceholder.typicode.com/posts/1
Method: PUT
Payload: {"id": 1, "userId": 1, "title": "Updated", "body": "New content"}
```

### DELETE
```
URL: https://jsonplaceholder.typicode.com/posts/1
Method: DELETE
```

---

## Using with Your Own APIs

### Replace these in service task:

1. **URL** → Your API endpoint
2. **Headers** → Add `Authorization: Bearer YOUR_TOKEN` if needed
3. **Payload** → Your JSON data (POST/PUT only)
4. **Result Variable** → Name to store response

### Access response in next task:

```
Result Variable: response
Maps to: response.responseBody (as JSON string)
         response.statusCode (200, 201, 400, etc.)
         response.responseHeaders (map of headers)
```

---

## Extract Data from Response

### Add mapping expression:

```
{
  "success": response.statusCode < 400,
  "data": response.responseBody | fromJson(),
  "status": response.statusCode
}
```

Now you have:
- `data` → Parsed JSON from response
- `success` → true if status < 400
- `status` → HTTP status code

---

## Error Handling

### Add Error Expression:

```
=if response.statusCode >= 400 then 
  error("API_ERROR", "HTTP " + response.statusCode)
else null
```

This throws an error if API returns 4xx or 5xx status.

---

## Configuration Paths

If your setup is different, update `pom.xml`:

### Find lines ~146 and ~162:

**For Camunda JAR:**
```xml
<outputDirectory>YOUR_CAMUNDA_CONNECTORS_PATH</outputDirectory>
```

**For Modeler Template:**
```xml
<outputDirectory>YOUR_MODELER_TEMPLATES_PATH</outputDirectory>
```

Then rebuild:
```bash
mvn clean package -DskipTests
mvn install
```

---

## Troubleshooting

### Connector not showing in Modeler?
```
1. Restart Camunda Modeler
2. Check file exists: element-templates/rest-connector.json
3. Verify JSON syntax (use VS Code)
```

### Getting 401/403 errors?
```
1. Check API token/credentials
2. Add to Headers: {"Authorization": "Bearer YOUR_TOKEN"}
3. Test with Postman first
```

### Getting 404 errors?
```
1. Verify URL is correct
2. Check if resource exists
3. Try the URL in browser first
```

### JAR not loading?
```
1. Verify JAR in: myconnectors/rest-connector-0.0.1-SNAPSHOT.jar
2. Check Camunda logs: docker logs <container>
3. Restart Docker: docker-compose restart
```

---

## Documentation

- **Features & Setup**: Read [README_CONNECTOR.md](README_CONNECTOR.md)
- **Detailed Deployment**: Read [DEPLOYMENT_GUIDE.md](DEPLOYMENT_GUIDE.md)
- **API Examples**: Read [API_EXAMPLES.md](API_EXAMPLES.md)
- **Full Project Details**: Read [PROJECT_SUMMARY.md](PROJECT_SUMMARY.md)

---

## Key Facts

✅ **Supports**: GET, POST, PUT, DELETE
✅ **Headers**: Any custom headers (Authorization, etc.)
✅ **Payloads**: Full JSON support
✅ **Responses**: Status code, body, headers captured
✅ **Built With**: Java 21, Apache HttpClient 5, Camunda 8.8

---

## Files Built

```
✅ rest-connector-0.0.1-SNAPSHOT.jar (15.7 MB)
✅ rest-connector.json (Element template)
✅ README_CONNECTOR.md (Documentation)
✅ DEPLOYMENT_GUIDE.md (Full setup guide)
✅ API_EXAMPLES.md (Real-world examples)
✅ PROJECT_SUMMARY.md (Project overview)
```

---

## Support

- **Camunda Docs**: https://docs.camunda.io/docs/components/connectors/
- **REST API Tips**: https://restfulapi.net/
- **Sample APIs**: https://jsonplaceholder.typicode.com/

---

**Ready to go!** 🚀 Build → Deploy → Test → Use!
