# REST Connector for Camunda 8.8 - Documentation Index

Welcome! This is your complete guide to the custom REST connector for Camunda 8.8.

## 📍 Start Here

### 🟢 First Time? (5 min)
👉 **[QUICKSTART.md](QUICKSTART.md)** - Get running in 5 minutes
- Build the connector
- Deploy to Camunda
- First test with sample API
- Common CRUD examples

### 🟡 Setting Up Properly? (20 min)
👉 **[DEPLOYMENT_GUIDE.md](DEPLOYMENT_GUIDE.md)** - Comprehensive setup guide
- Prerequisites and installation
- Automated deployment
- Manual deployment
- Configuration paths
- Using the connector
- Troubleshooting

### 🔴 Need Examples? (30 min)
👉 **[API_EXAMPLES.md](API_EXAMPLES.md)** - Real-world API examples
- GET requests with various options
- POST requests (creating data)
- PUT requests (updating data)
- DELETE requests (removing data)
- Authentication methods
- Error handling
- Real-world scenarios (CRM, E-Commerce, HR, Invoicing)

---

## 📚 Complete Documentation

| Document | Purpose | Read Time |
|----------|---------|-----------|
| [QUICKSTART.md](QUICKSTART.md) | 5-minute setup guide | 5 min |
| [README_CONNECTOR.md](README_CONNECTOR.md) | Feature overview & structure | 10 min |
| [DEPLOYMENT_GUIDE.md](DEPLOYMENT_GUIDE.md) | Full deployment & troubleshooting | 20 min |
| [API_EXAMPLES.md](API_EXAMPLES.md) | Real-world usage examples | 30 min |
| [PROJECT_SUMMARY.md](PROJECT_SUMMARY.md) | Project overview & status | 10 min |
| [POM_REFERENCE.xml](POM_REFERENCE.xml) | Maven configuration reference | - |

---

## 🎯 By Use Case

### "I just want to get this working"
1. [QUICKSTART.md](QUICKSTART.md) - Follow 5-minute setup
2. Test with JSONPlaceholder API (provided examples)

### "I need to deploy to production"
1. [DEPLOYMENT_GUIDE.md](DEPLOYMENT_GUIDE.md) - Deployment paths & config
2. [README_CONNECTOR.md](README_CONNECTOR.md) - Features & capabilities
3. Security best practices section in DEPLOYMENT_GUIDE

### "I need to integrate with my API"
1. [API_EXAMPLES.md](API_EXAMPLES.md) - Find similar example
2. Update URL, headers, and payload for your API
3. [DEPLOYMENT_GUIDE.md](DEPLOYMENT_GUIDE.md) - Error handling section

### "Something isn't working"
1. [DEPLOYMENT_GUIDE.md](DEPLOYMENT_GUIDE.md#troubleshooting) - Troubleshooting section
2. Check specific error in the list
3. Follow solution steps
4. Review logs in Docker

### "I want to understand the project"
1. [PROJECT_SUMMARY.md](PROJECT_SUMMARY.md) - Complete overview
2. [README_CONNECTOR.md](README_CONNECTOR.md) - Technical details
3. [pom.xml](pom.xml) - Build configuration

---

## 🚀 Quick Commands

### Build the connector
```bash
cd d:\try2026demo\photonrestconnector\demo
mvn clean package -DskipTests
```

### Deploy to Camunda
```bash
mvn install
```

### Restart Camunda
```bash
cd D:\try2026demo\camunda-distributions\docker-compose\versions\camunda-8.8
docker-compose down
docker-compose up -d
```

### Run tests
```bash
mvn test
```

### Check logs
```bash
docker logs <container-name> -f --tail 100
```

---

## 📁 Project Files

### Source Code
- `src/main/java/com/example/demo/RestConnectorFunction.java` - Main connector
- `src/main/java/com/example/demo/RestConnectorRequest.java` - Request model
- `src/main/java/com/example/demo/RestConnectorResponse.java` - Response model
- `src/test/java/com/example/demo/RestConnectorFunctionTest.java` - Unit tests

### Generated/Built
- `target/rest-connector-0.0.1-SNAPSHOT.jar` - Connector JAR (built)
- `element-templates/rest-connector.json` - Camunda element template (auto-generated)

### Samples
- `samples/get-example.json` - Sample GET request
- `samples/post-example.json` - Sample POST request
- `samples/put-example.json` - Sample PUT request
- `samples/delete-example.json` - Sample DELETE request
- `samples/response-example.json` - Sample response format

### Configuration
- `pom.xml` - Maven configuration (main)
- `POM_REFERENCE.xml` - Clean pom.xml reference

---

## 🔧 Key Features

✅ **HTTP Methods**: GET, POST, PUT, DELETE
✅ **Headers**: Custom headers with any values
✅ **JSON Payloads**: Full JSON request/response support
✅ **CRUD Operations**: Create, Read, Update, Delete
✅ **Authentication**: Bearer token, Basic, API Key, OAuth
✅ **Error Handling**: Camunda error expressions & retries
✅ **Response Mapping**: Map responses to process variables
✅ **Dynamic URLs**: FEEL expressions in URLs
✅ **Auto Deployment**: mvn install copies files automatically

---

## 🎯 What the Connector Does

The REST Connector allows your Camunda processes to:

1. **Call External APIs** from your BPMN processes
2. **Send Data** - POST/PUT JSON payloads to APIs
3. **Receive Data** - GET requests from APIs
4. **Delete Data** - DELETE requests to APIs
5. **Handle Authentication** - Any HTTP headers including auth tokens
6. **Map Responses** - Capture and use API responses in your process
7. **Handle Errors** - Integrated error handling and retries

---

## 📊 Technology Stack

| Component | Version |
|-----------|---------|
| Java | 21 |
| Camunda | 8.8.2 |
| Apache HttpClient | 5.3.1 |
| Jackson (JSON) | 2.20.0 |
| Maven | 3.6+ |

---

## 💡 Common Tasks

### Add REST call to your process
1. Create Service Task in BPMN diagram
2. Select "REST Connector" from template dropdown
3. Configure: URL, Method, Headers, Payload
4. Set Result Variable
5. Deploy & run

### Parse JSON response
```
{
  "data": response.responseBody | fromJson(),
  "status": response.statusCode
}
```

### Handle API errors
```
=if response.statusCode >= 400 then 
  error("API_ERROR")
else null
```

### Use authentication
```json
{
  "Authorization": "Bearer " + apiToken,
  "Content-Type": "application/json"
}
```

---

## ❓ FAQ

### Q: Where are the files deployed?
**A:** 
- JAR: `D:\try2026demo\camunda-distributions\docker-compose\versions\camunda-8.8\myconnectors\`
- Template: `D:\camunda-modeler-5.41.0-win-x64\resources\element-templates\`

(See DEPLOYMENT_GUIDE.md to change these paths)

### Q: Can I use with my company's API?
**A:** Yes! Update the URL, headers, and payload for your API. See API_EXAMPLES.md for patterns.

### Q: How do I test it?
**A:** See QUICKSTART.md for JSONPlaceholder test API. It's free and requires no auth.

### Q: What if the API returns an error?
**A:** See DEPLOYMENT_GUIDE.md - Error handling section. Use error expressions or retries.

### Q: Can I add my own properties to the connector?
**A:** Yes, edit RestConnectorRequest.java and add @TemplateProperty annotations, then rebuild.

### Q: How do I debug?
**A:** Check Docker logs with: `docker logs <container-name> -f --tail 100`

### Q: What Java version is required?
**A:** Java 21 (configured in pom.xml)

### Q: Can I use with Camunda Cloud?
**A:** This is built for self-managed Camunda 8.8. Camunda Cloud uses a different deployment model.

---

## 📞 Need Help?

1. **Setup Issues**: See [DEPLOYMENT_GUIDE.md](DEPLOYMENT_GUIDE.md#troubleshooting)
2. **API Integration**: See [API_EXAMPLES.md](API_EXAMPLES.md)
3. **Feature Questions**: See [README_CONNECTOR.md](README_CONNECTOR.md)
4. **Camunda Docs**: https://docs.camunda.io/docs/components/connectors/

---

## ✅ Verification Checklist

- ✅ Java 21 installed
- ✅ Maven installed
- ✅ Camunda 8.8 Docker running
- ✅ JAR built: `target/rest-connector-0.0.1-SNAPSHOT.jar`
- ✅ Template generated: `element-templates/rest-connector.json`
- ✅ Files deployed to Camunda directories
- ✅ Camunda services restarted
- ✅ Connector appears in Modeler template dropdown

---

## 🚀 Next Steps

1. **Read [QUICKSTART.md](QUICKSTART.md)** (5 min)
2. **Build & deploy** the connector
3. **Test with sample API** (JSONPlaceholder)
4. **Integrate with your API** using [API_EXAMPLES.md](API_EXAMPLES.md)
5. **Deploy processes** to Camunda

---

## 📄 File Versions

- **Connector Version**: 0.0.1-SNAPSHOT
- **Camunda Version**: 8.8.2
- **Java Version**: 21
- **Last Updated**: December 14, 2025

---

## 📝 Notes

- All documentation is included in Markdown format
- Sample requests provided in JSON format
- Complete source code with comments
- Element template auto-generated from Java annotations
- Ready for production deployment

---

**Start with [QUICKSTART.md](QUICKSTART.md) and enjoy!** 🎉
