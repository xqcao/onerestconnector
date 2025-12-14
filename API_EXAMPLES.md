# REST Connector - Complete API Examples

This document provides comprehensive examples for using the REST Connector with various API scenarios.

## Table of Contents
1. [GET Requests](#get-requests)
2. [POST Requests (CREATE)](#post-requests-create)
3. [PUT Requests (UPDATE)](#put-requests-update)
4. [DELETE Requests](#delete-requests)
5. [Authentication Examples](#authentication-examples)
6. [Error Handling](#error-handling)
7. [Real-World Examples](#real-world-examples)

---

## GET Requests

### Basic GET Request
```json
{
  "method": "GET",
  "url": "https://jsonplaceholder.typicode.com/posts/1",
  "headers": {
    "Accept": "application/json"
  }
}
```

**Expected Response:**
```json
{
  "statusCode": 200,
  "responseBody": "{\"userId\": 1, \"id\": 1, \"title\": \"...\", \"body\": \"...\"}",
  "responseHeaders": {
    "Content-Type": "application/json"
  }
}
```

### GET with Query Parameters
In Camunda BPMN, use FEEL expressions for dynamic URLs:

**Service Task Configuration:**
```
URL: =baseUrl + "/users/" + userId + "?filter=active"
Method: GET
Headers: {"Accept": "application/json"}
```

**Process Variables:**
- `baseUrl` = "https://api.example.com"
- `userId` = "123"

**Result URL:** `https://api.example.com/users/123?filter=active`

### GET with Authentication
```json
{
  "method": "GET",
  "url": "https://api.github.com/user",
  "headers": {
    "Accept": "application/vnd.github.v3+json",
    "Authorization": "Bearer ghp_xxxxxxxxxxxx"
  }
}
```

### GET with Custom Headers
```json
{
  "method": "GET",
  "url": "https://api.example.com/data",
  "headers": {
    "Accept": "application/json",
    "User-Agent": "CamundaConnector/1.0",
    "X-API-Key": "your-api-key-here",
    "X-Request-ID": "req-12345"
  }
}
```

---

## POST Requests (CREATE)

### Simple POST Request
```json
{
  "method": "POST",
  "url": "https://jsonplaceholder.typicode.com/posts",
  "headers": {
    "Content-Type": "application/json"
  },
  "payload": "{\"userId\": 1, \"title\": \"New Post\", \"body\": \"This is a new post\"}"
}
```

**Expected Response:**
```json
{
  "statusCode": 201,
  "responseBody": "{\"id\": 101, \"userId\": 1, \"title\": \"New Post\", \"body\": \"This is a new post\"}",
  "responseHeaders": {
    "Content-Type": "application/json"
  }
}
```

### POST with Dynamic Data from Process Variables

**Service Task Configuration:**
```
URL: https://api.example.com/orders
Method: POST
Headers: {
  "Content-Type": "application/json",
  "Authorization": "Bearer " + apiToken
}
Payload: {
  "customerId": customerId,
  "orderId": orderId,
  "items": orderItems,
  "totalAmount": totalAmount,
  "notes": customerNotes
}
```

### POST with Complex JSON Payload
```json
{
  "method": "POST",
  "url": "https://api.example.com/customers",
  "headers": {
    "Content-Type": "application/json",
    "Authorization": "Bearer token"
  },
  "payload": "{\"firstName\": \"John\", \"lastName\": \"Doe\", \"email\": \"john@example.com\", \"phone\": \"555-1234\", \"address\": {\"street\": \"123 Main St\", \"city\": \"New York\", \"zip\": \"10001\"}, \"tags\": [\"vip\", \"premium\"]}"
}
```

### POST with Form Data
Note: Current connector sends JSON. For form-encoded data, convert to JSON:

```json
{
  "method": "POST",
  "url": "https://api.example.com/login",
  "headers": {
    "Content-Type": "application/json"
  },
  "payload": "{\"username\": \"user@example.com\", \"password\": \"secure_password\"}"
}
```

### POST Upload-like Operation
```json
{
  "method": "POST",
  "url": "https://api.example.com/documents",
  "headers": {
    "Content-Type": "application/json",
    "Authorization": "Bearer token"
  },
  "payload": "{\"fileName\": \"document.pdf\", \"fileSize\": 1024, \"fileType\": \"application/pdf\", \"base64Content\": \"JVBERi0xLjQKJeLjz9...\"}"
}
```

---

## PUT Requests (UPDATE)

### Basic PUT Request
```json
{
  "method": "PUT",
  "url": "https://jsonplaceholder.typicode.com/posts/1",
  "headers": {
    "Content-Type": "application/json"
  },
  "payload": "{\"id\": 1, \"userId\": 1, \"title\": \"Updated Title\", \"body\": \"Updated body content\"}"
}
```

### PUT with ID from Process Variable
**Service Task Configuration:**
```
URL: ="https://api.example.com/users/" + userId
Method: PUT
Headers: {
  "Content-Type": "application/json",
  "Authorization": "Bearer " + token
}
Payload: {
  "name": newName,
  "email": newEmail,
  "phone": newPhone,
  "status": "active"
}
```

### Partial Update (Some APIs)
```json
{
  "method": "PUT",
  "url": "https://api.example.com/orders/12345",
  "headers": {
    "Content-Type": "application/json",
    "Authorization": "Bearer token"
  },
  "payload": "{\"status\": \"shipped\", \"trackingNumber\": \"TRK123456\", \"estimatedDelivery\": \"2025-12-20\"}"
}
```

### Update User Profile
```json
{
  "method": "PUT",
  "url": "https://api.example.com/profile",
  "headers": {
    "Content-Type": "application/json",
    "Authorization": "Bearer " + userToken
  },
  "payload": "{\"firstName\": \"Jane\", \"lastName\": \"Smith\", \"bio\": \"Updated bio\", \"profilePicture\": \"https://example.com/pic.jpg\"}"
}
```

---

## DELETE Requests

### Basic DELETE
```json
{
  "method": "DELETE",
  "url": "https://jsonplaceholder.typicode.com/posts/1",
  "headers": {
    "Accept": "application/json"
  }
}
```

### DELETE with Authorization
```json
{
  "method": "DELETE",
  "url": "https://api.example.com/users/12345",
  "headers": {
    "Authorization": "Bearer token",
    "Accept": "application/json"
  }
}
```

### DELETE with ID from Process Variable
**Service Task Configuration:**
```
URL: ="https://api.example.com/items/" + itemId
Method: DELETE
Headers: {
  "Authorization": "Bearer " + token,
  "Accept": "application/json"
}
```

### Soft Delete (API-specific)
```json
{
  "method": "DELETE",
  "url": "https://api.example.com/records/789",
  "headers": {
    "Authorization": "Bearer token"
  }
}
```

Expected response:
```json
{
  "statusCode": 200,
  "responseBody": "{\"message\": \"Record deleted\", \"id\": 789}",
  "responseHeaders": {}
}
```

---

## Authentication Examples

### Bearer Token Authentication
```json
{
  "method": "GET",
  "url": "https://api.example.com/protected",
  "headers": {
    "Authorization": "Bearer eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9..."
  }
}
```

### Basic Authentication
```json
{
  "method": "GET",
  "url": "https://api.example.com/data",
  "headers": {
    "Authorization": "Basic dXNlcm5hbWU6cGFzc3dvcmQ="
  }
}
```
(Base64 encoded "username:password")

### API Key in Header
```json
{
  "method": "GET",
  "url": "https://api.example.com/search",
  "headers": {
    "X-API-Key": "your-api-key-12345",
    "Accept": "application/json"
  }
}
```

### OAuth Token
```json
{
  "method": "POST",
  "url": "https://api.example.com/resource",
  "headers": {
    "Authorization": "Bearer " + oauthAccessToken,
    "Content-Type": "application/json"
  },
  "payload": "{\"data\": \"value\"}"
}
```

### Custom Auth Headers
```json
{
  "method": "GET",
  "url": "https://api.example.com/data",
  "headers": {
    "X-Client-ID": "client-123",
    "X-Client-Secret": "secret-xyz",
    "X-Timestamp": "1702576200",
    "X-Signature": "sha256_signature_here"
  }
}
```

---

## Error Handling

### Handling Different HTTP Status Codes

In Camunda, use error expressions:

```
Error Expression: =if response.statusCode >= 400 then 
  error("HTTP_ERROR", 
    "Status: " + response.statusCode + ", Body: " + response.responseBody)
else null
```

### Retry Configuration
In Service Task properties:

**Retries:** `3`
**Retry Backoff:** `PT5S` (5 seconds between retries)

### Different Error Responses

**200 OK - Success:**
```json
{
  "statusCode": 200,
  "responseBody": "{\"success\": true, \"data\": {...}}"
}
```

**201 Created - Success:**
```json
{
  "statusCode": 201,
  "responseBody": "{\"id\": 123, \"created\": true}"
}
```

**400 Bad Request - Client Error:**
```json
{
  "statusCode": 400,
  "responseBody": "{\"error\": \"Invalid request\", \"details\": \"Missing required field: email\"}"
}
```

**401 Unauthorized - Auth Error:**
```json
{
  "statusCode": 401,
  "responseBody": "{\"error\": \"Unauthorized\", \"message\": \"Invalid or expired token\"}"
}
```

**403 Forbidden - Permission Error:**
```json
{
  "statusCode": 403,
  "responseBody": "{\"error\": \"Forbidden\", \"message\": \"User doesn't have permission\"}"
}
```

**404 Not Found:**
```json
{
  "statusCode": 404,
  "responseBody": "{\"error\": \"Not Found\", \"message\": \"Resource doesn't exist\"}"
}
```

**500 Server Error:**
```json
{
  "statusCode": 500,
  "responseBody": "{\"error\": \"Internal Server Error\", \"message\": \"Something went wrong\"}"
}
```

---

## Real-World Examples

### Example 1: Customer Management System

#### Create New Customer
```json
{
  "method": "POST",
  "url": "https://crm.example.com/api/v1/customers",
  "headers": {
    "Content-Type": "application/json",
    "Authorization": "Bearer api_key_12345",
    "X-Request-ID": "req-001"
  },
  "payload": "{\"firstName\": \"Alice\", \"lastName\": \"Johnson\", \"email\": \"alice@example.com\", \"phone\": \"555-0001\", \"company\": \"ACME Corp\", \"tier\": \"gold\"}"
}
```

#### Fetch Customer Details
```json
{
  "method": "GET",
  "url": "https://crm.example.com/api/v1/customers/CUST-12345",
  "headers": {
    "Authorization": "Bearer api_key_12345",
    "Accept": "application/json"
  }
}
```

#### Update Customer Status
```json
{
  "method": "PUT",
  "url": "https://crm.example.com/api/v1/customers/CUST-12345",
  "headers": {
    "Content-Type": "application/json",
    "Authorization": "Bearer api_key_12345"
  },
  "payload": "{\"status\": \"active\", \"lastUpdated\": \"2025-12-14T17:00:00Z\"}"
}
```

### Example 2: E-Commerce Order Processing

#### Create Order
```json
{
  "method": "POST",
  "url": "https://shop.example.com/api/orders",
  "headers": {
    "Content-Type": "application/json",
    "Authorization": "Bearer shop_token"
  },
  "payload": "{\"customerId\": \"CUST-001\", \"items\": [{\"sku\": \"PROD-A\", \"quantity\": 2, \"price\": 29.99}, {\"sku\": \"PROD-B\", \"quantity\": 1, \"price\": 49.99}], \"shippingAddress\": {\"street\": \"123 Main\", \"city\": \"NYC\", \"zip\": \"10001\"}, \"paymentMethod\": \"credit_card\"}"
}
```

#### Update Order Status
```json
{
  "method": "PUT",
  "url": "https://shop.example.com/api/orders/ORD-2025-001",
  "headers": {
    "Content-Type": "application/json",
    "Authorization": "Bearer shop_token"
  },
  "payload": "{\"status\": \"shipped\", \"carrier\": \"FedEx\", \"trackingNumber\": \"794604074412\"}"
}
```

#### Check Inventory
```json
{
  "method": "GET",
  "url": "https://shop.example.com/api/products/PROD-A/inventory",
  "headers": {
    "Authorization": "Bearer shop_token"
  }
}
```

### Example 3: HR System Integration

#### Create Employee Record
```json
{
  "method": "POST",
  "url": "https://hr.example.com/api/employees",
  "headers": {
    "Content-Type": "application/json",
    "Authorization": "Bearer hr_admin_token"
  },
  "payload": "{\"firstName\": \"Bob\", \"lastName\": \"Smith\", \"email\": \"bob.smith@company.com\", \"department\": \"Engineering\", \"position\": \"Senior Developer\", \"startDate\": \"2025-12-15\", \"salary\": 120000, \"manager\": \"MGR-001\"}"
}
```

#### Get Employee Details
```json
{
  "method": "GET",
  "url": "https://hr.example.com/api/employees/EMP-001",
  "headers": {
    "Authorization": "Bearer hr_admin_token"
  }
}
```

#### Update Leave Request
```json
{
  "method": "PUT",
  "url": "https://hr.example.com/api/leaves/LEAVE-123",
  "headers": {
    "Content-Type": "application/json",
    "Authorization": "Bearer hr_admin_token"
  },
  "payload": "{\"status\": \"approved\", \"approvedBy\": \"MGR-001\", \"approvalDate\": \"2025-12-14\"}"
}
```

### Example 4: Invoice Management

#### Create Invoice
```json
{
  "method": "POST",
  "url": "https://billing.example.com/api/invoices",
  "headers": {
    "Content-Type": "application/json",
    "Authorization": "Bearer billing_token"
  },
  "payload": "{\"customerId\": \"CUST-001\", \"invoiceNumber\": \"INV-2025-001\", \"issueDate\": \"2025-12-14\", \"dueDate\": \"2025-12-31\", \"items\": [{\"description\": \"Service A\", \"quantity\": 1, \"unitPrice\": 1000}, {\"description\": \"Service B\", \"quantity\": 2, \"unitPrice\": 500}], \"totalAmount\": 2000, \"tax\": 200}"
}
```

#### Mark Invoice as Paid
```json
{
  "method": "PUT",
  "url": "https://billing.example.com/api/invoices/INV-2025-001",
  "headers": {
    "Content-Type": "application/json",
    "Authorization": "Bearer billing_token"
  },
  "payload": "{\"status\": \"paid\", \"paymentDate\": \"2025-12-15\", \"paymentMethod\": \"bank_transfer\", \"referenceNumber\": \"TXN-12345\"}"
}
```

---

## Testing These Examples

### Using the Connector in a BPMN Process

1. Add a Service Task to your process
2. Set it to use the REST Connector template
3. Configure the properties (URL, Method, Headers, Payload)
4. Set a Result Variable: `apiResponse`
5. After the task, you can access:
   - `apiResponse.statusCode`
   - `apiResponse.responseBody`
   - `apiResponse.responseHeaders`

### Example Process Expression
```
Output Variable: apiResponse
Result Expression: {
  "success": apiResponse.statusCode < 400,
  "data": apiResponse.responseBody | fromJson(),
  "httpCode": apiResponse.statusCode
}
```

---

## Tips and Best Practices

1. **Always validate responses** - Check status code and parse JSON safely
2. **Use FEEL expressions** - Dynamically build URLs and headers
3. **Handle errors gracefully** - Use error expressions and retries
4. **Log important information** - Use process variables for tracking
5. **Test with Postman first** - Before deploying in Camunda
6. **Keep sensitive data safe** - Don't hardcode credentials
7. **Use meaningful error messages** - For debugging and monitoring

## Resources

- [REST API Best Practices](https://restfulapi.net/)
- [HTTP Status Codes](https://httpwg.org/specs/rfc7231.html#status.codes)
- [JSON Format](https://www.json.org/)
- [Camunda FEEL Expressions](https://docs.camunda.io/docs/components/concepts/expressions/feel/what-is-feel/)
