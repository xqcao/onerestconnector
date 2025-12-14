package com.example.demo;

import io.camunda.connector.api.annotation.OutboundConnector;
import io.camunda.connector.api.outbound.OutboundConnectorContext;
import io.camunda.connector.api.outbound.OutboundConnectorFunction;
import io.camunda.connector.generator.java.annotation.ElementTemplate;
import org.apache.hc.client5.http.classic.methods.*;
import org.apache.hc.client5.http.impl.classic.CloseableHttpClient;
import org.apache.hc.client5.http.impl.classic.HttpClients;
import org.apache.hc.core5.http.ClassicHttpResponse;
import org.apache.hc.core5.http.ContentType;
import org.apache.hc.core5.http.HttpEntity;
import org.apache.hc.core5.http.io.entity.EntityUtils;
import org.apache.hc.core5.http.io.entity.StringEntity;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.Map;

@OutboundConnector(
    name = "REST_CONNECTOR",
    inputVariables = {"url", "method", "headers", "payload"},
    type = "com.example.demo.RestConnector.v1"
)
@ElementTemplate(
    name = "REST Connector",
    id = "com.example.demo.RestConnector.v1",
    description = "A connector to perform REST API calls with CRUD operations",
    inputDataClass = RestConnectorRequest.class,
    outputDataClass = RestConnectorResponse.class
)
public class RestConnectorFunction implements OutboundConnectorFunction {

  private static final Logger LOGGER = LoggerFactory.getLogger(RestConnectorFunction.class);

  @Override
  public Object execute(OutboundConnectorContext context) throws Exception {
    var request = context.bindVariables(RestConnectorRequest.class);
    return executeConnector(request);
  }

  private RestConnectorResponse executeConnector(RestConnectorRequest request) throws IOException {
    RestConnectorResponse response = new RestConnectorResponse();

    // Log request details
    LOGGER.info("=== REST Connector Request ===");
    LOGGER.info("URL: {}", request.getUrl());
    LOGGER.info("Method: {}", request.getMethod());
    if (request.getHeaders() != null && !request.getHeaders().isEmpty()) {
      LOGGER.info("Headers: {}", request.getHeaders());
    } else {
      LOGGER.info("Headers: None");
    }
    if (request.getPayload() != null && !request.getPayload().isEmpty()) {
      LOGGER.info("Payload: {}", request.getPayload());
    } else {
      LOGGER.info("Payload: None");
    }
    LOGGER.info("=== End Request Details ===");

    try (CloseableHttpClient httpClient = HttpClients.createDefault()) {
      HttpUriRequestBase httpRequest = createHttpRequest(request);

      // Set headers
      if (request.getHeaders() != null) {
        for (Map.Entry<String, String> header : request.getHeaders().entrySet()) {
          httpRequest.setHeader(header.getKey(), header.getValue());
        }
      }

      // Execute request
      try (ClassicHttpResponse httpResponse = httpClient.execute(httpRequest)) {
        response.setStatusCode(httpResponse.getCode());

        // Get response body
        HttpEntity entity = httpResponse.getEntity();
        if (entity != null) {
          try {
            response.setResponseBody(EntityUtils.toString(entity, StandardCharsets.UTF_8));
          } catch (Exception e) {
            response.setResponseBody("Error reading response: " + e.getMessage());
          }
        }

        // Get response headers
        Map<String, String> responseHeaders = new HashMap<>();
        for (var header : httpResponse.getHeaders()) {
          responseHeaders.put(header.getName(), header.getValue());
        }
        response.setResponseHeaders(responseHeaders);
      }
    }

    // Log response details
    LOGGER.info("=== REST Connector Response ===");
    LOGGER.info("Status Code: {}", response.getStatusCode());
    if (response.getResponseBody() != null && !response.getResponseBody().isEmpty()) {
      String bodyPreview = response.getResponseBody().length() > 500
          ? response.getResponseBody().substring(0, 500) + "..."
          : response.getResponseBody();
      LOGGER.info("Response Body: {}", bodyPreview);
    } else {
      LOGGER.info("Response Body: None");
    }
    if (response.getResponseHeaders() != null && !response.getResponseHeaders().isEmpty()) {
      LOGGER.info("Response Headers: {}", response.getResponseHeaders());
    } else {
      LOGGER.info("Response Headers: None");
    }
    LOGGER.info("=== End Response Details ===");

    return response;
  }

  private HttpUriRequestBase createHttpRequest(RestConnectorRequest request) {
    String method = request.getMethod().toUpperCase();
    String url = request.getUrl();

    HttpUriRequestBase httpRequest;
    switch (method) {
      case "GET":
        httpRequest = new HttpGet(url);
        break;
      case "POST":
        HttpPost post = new HttpPost(url);
        if (request.getPayload() != null) {
          post.setEntity(new StringEntity(request.getPayload(), ContentType.APPLICATION_JSON));
        }
        httpRequest = post;
        break;
      case "PUT":
        HttpPut put = new HttpPut(url);
        if (request.getPayload() != null) {
          put.setEntity(new StringEntity(request.getPayload(), ContentType.APPLICATION_JSON));
        }
        httpRequest = put;
        break;
      case "DELETE":
        httpRequest = new HttpDelete(url);
        break;
      default:
        throw new IllegalArgumentException("Unsupported HTTP method: " + method);
    }

    return httpRequest;
  }
}