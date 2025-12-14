# 🚀 Getting Started with REST Connector for Camunda 8.8

Welcome! This file will get you up and running in minutes.

## What You Have

A complete, production-ready **REST Connector** for Camunda 8.8 that allows your processes to:
- Make API calls (GET, POST, PUT, DELETE)
- Send JSON payloads
- Receive JSON responses
- Handle authentication
- Manage errors with retries

## In 3 Minutes

### 1️⃣ Build it
```powershell
cd d:\try2026demo\photonrestconnector\demo
mvn clean package -DskipTests
```

### 2️⃣ Deploy it
```powershell
mvn install
```

### 3️⃣ Restart Camunda
```powershell
cd D:\try2026demo\camunda-distributions\docker-compose\versions\camunda-8.8
docker-compose down
docker-compose up -d
```

**That's it!** The connector is now available in Camunda Modeler.

---

## Test It (2 Minutes)

1. Open **Camunda Modeler**
2. Create a **New BPMN Diagram**
3. Add a **Service Task**
4. Select **"REST Connector"** from template dropdown
5. Configure:
   - **URL**: `https://jsonplaceholder.typicode.com/users/1`
   - **Method**: `GET`
   - **Headers**: `{"Accept": "application/json"}`
   - **Result Variable**: `user`
6. **Save and deploy**

Now your process can call REST APIs! 🎉

---

## 📚 Documentation Guide

- **Quick Start** → [QUICKSTART.md](QUICKSTART.md) (5 min read)
- **Deployment** → [DEPLOYMENT_GUIDE.md](DEPLOYMENT_GUIDE.md) (20 min read)
- **API Examples** → [API_EXAMPLES.md](API_EXAMPLES.md) (30 min read)
- **All Docs** → [INDEX.md](INDEX.md) (navigation guide)

---

## What's Included

✅ **Connector JAR** - `target/rest-connector-0.0.1-SNAPSHOT.jar` (15.7 MB)
✅ **Element Template** - `element-templates/rest-connector.json`
✅ **Source Code** - 3 Java files with full documentation
✅ **Unit Tests** - Example tests included
✅ **Samples** - GET, POST, PUT, DELETE examples
✅ **6 Complete Guides** - Everything documented

---

## Key Features

| Feature | Status |
|---------|--------|
| GET requests | ✅ |
| POST requests | ✅ |
| PUT requests | ✅ |
| DELETE requests | ✅ |
| Custom headers | ✅ |
| JSON payloads | ✅ |
| Authentication | ✅ |
| Error handling | ✅ |
| Auto-deploy | ✅ |

---

## Real-World Example

### Create a user in your API:

```json
{
  "method": "POST",
  "url": "https://api.yourcompany.com/users",
  "headers": {
    "Content-Type": "application/json",
    "Authorization": "Bearer YOUR_TOKEN"
  },
  "payload": {
    "name": "John Doe",
    "email": "john@example.com"
  }
}
```

### Response:
```json
{
  "statusCode": 201,
  "responseBody": "{\"id\": 123, \"name\": \"John Doe\", ...}",
  "responseHeaders": {"Content-Type": "application/json"}
}
```

---

## Troubleshooting

### Connector not showing in Modeler?
```bash
# Check file exists
ls D:\camunda-modeler-5.41.0-win-x64\resources\element-templates\rest-connector.json

# Restart Modeler
```

### Getting 401 (Unauthorized)?
```
Check your API token is valid
Add correct Authorization header
```

### Getting 404 (Not Found)?
```
Verify the URL is correct
Check if resource exists
Test URL in browser first
```

### JAR not loading?
```bash
# Check JAR exists
ls D:\try2026demo\camunda-distributions\docker-compose\versions\camunda-8.8\myconnectors\rest-connector-0.0.1-SNAPSHOT.jar

# Restart Camunda
docker-compose restart
```

See [DEPLOYMENT_GUIDE.md](DEPLOYMENT_GUIDE.md) for detailed troubleshooting.

---

## Next Steps

1. ✅ **Understand**: Read [README_CONNECTOR.md](README_CONNECTOR.md)
2. ✅ **Deploy**: Follow [QUICKSTART.md](QUICKSTART.md)
3. ✅ **Learn**: Check [API_EXAMPLES.md](API_EXAMPLES.md)
4. ✅ **Integrate**: Use your own APIs
5. ✅ **Monitor**: Check Camunda Operate

---

## File Locations

```
Project: d:\try2026demo\photonrestconnector\demo\

Build Output:
  JAR: target/rest-connector-0.0.1-SNAPSHOT.jar
  Template: element-templates/rest-connector.json

Source Code:
  src/main/java/com/example/demo/RestConnectorFunction.java
  src/main/java/com/example/demo/RestConnectorRequest.java
  src/main/java/com/example/demo/RestConnectorResponse.java

Documentation:
  INDEX.md (Start here for navigation)
  QUICKSTART.md (5-minute setup)
  DEPLOYMENT_GUIDE.md (Full guide)
  API_EXAMPLES.md (Real-world examples)
  README_CONNECTOR.md (Features)
  PROJECT_SUMMARY.md (Overview)
```

---

## Quick Reference

### Build Command
```bash
mvn clean package -DskipTests
```

### Deploy Command
```bash
mvn install
```

### Test Command
```bash
mvn test
```

### Clean Command
```bash
mvn clean
```

---

## Supported HTTP Methods

```
Method | Use Case
-------|----------
GET    | Fetch data
POST   | Create data
PUT    | Update data
DELETE | Remove data
```

---

## Common Headers

```json
{
  "Authorization": "Bearer token123",
  "Content-Type": "application/json",
  "Accept": "application/json",
  "X-API-Key": "key123"
}
```

---

## Process Variable Mapping

```
After REST Connector task, you have:
  response.statusCode    → HTTP status (200, 201, 400, etc.)
  response.responseBody  → Response data (JSON string)
  response.responseHeaders → Response headers (map)
```

### Parse JSON Response
```
{
  "data": response.responseBody | fromJson()
}
```

---

## Support

- **Getting Started** → This file
- **Quick Setup** → [QUICKSTART.md](QUICKSTART.md)
- **Deployment Issues** → [DEPLOYMENT_GUIDE.md](DEPLOYMENT_GUIDE.md)
- **API Integration** → [API_EXAMPLES.md](API_EXAMPLES.md)
- **Documentation Index** → [INDEX.md](INDEX.md)

---

## Key Information

| Item | Value |
|------|-------|
| Java Version | 21 |
| Camunda Version | 8.8.2 |
| JAR Size | 15.7 MB |
| Build Time | ~4 seconds |
| Deploy Time | Automatic |

---

## Security Tips

1. ✅ Never hardcode credentials
2. ✅ Use environment variables
3. ✅ Use HTTPS for all calls
4. ✅ Validate API responses
5. ✅ Log errors (not sensitive data)

---

## Testing Your Setup

### Simple Test
```
URL: https://jsonplaceholder.typicode.com/users/1
Method: GET
Expected: statusCode = 200
```

### POST Test
```
URL: https://jsonplaceholder.typicode.com/posts
Method: POST
Payload: {"userId": 1, "title": "Test", "body": "Content"}
Expected: statusCode = 201
```

---

## Performance Notes

- No connection pooling overhead
- Lightweight JSON processing
- Fast HTTP requests
- Minimal memory footprint
- Scales with Camunda instances

---

## What's Next?

1. **Build**: Run `mvn clean package -DskipTests`
2. **Deploy**: Run `mvn install`
3. **Restart**: Restart Camunda services
4. **Test**: Open Camunda Modeler
5. **Learn**: Read [API_EXAMPLES.md](API_EXAMPLES.md)
6. **Integrate**: Connect to your APIs
7. **Monitor**: Check Camunda Operate

---

## Questions?

- **How do I...?** → Check [API_EXAMPLES.md](API_EXAMPLES.md)
- **It's not working** → See [DEPLOYMENT_GUIDE.md](DEPLOYMENT_GUIDE.md#troubleshooting)
- **What can it do?** → Read [README_CONNECTOR.md](README_CONNECTOR.md)
- **Where do I start?** → You're reading it! 📄

---

**Ready? Let's go!** 🚀

See [QUICKSTART.md](QUICKSTART.md) for next steps.
