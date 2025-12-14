package com.example.demo;

import io.camunda.connector.generator.java.annotation.TemplateProperty;
import io.camunda.connector.generator.java.annotation.TemplateProperty.PropertyType;
import java.util.Map;

public class RestConnectorResponse {

  @TemplateProperty(
      id = "statusCode",
      label = "Status Code",
      description = "HTTP response status code",
      group = "output"
  )
  private int statusCode;

  @TemplateProperty(
      id = "responseBody",
      label = "Response Body",
      description = "The response body as string",
      group = "output",
      type = PropertyType.Text
  )
  private String responseBody;

  @TemplateProperty(
      id = "responseHeaders",
      label = "Response Headers",
      description = "HTTP response headers",
      group = "output",
      type = PropertyType.Text
  )
  private Map<String, String> responseHeaders;

  // Getters and setters
  public int getStatusCode() {
    return statusCode;
  }

  public void setStatusCode(int statusCode) {
    this.statusCode = statusCode;
  }

  public String getResponseBody() {
    return responseBody;
  }

  public void setResponseBody(String responseBody) {
    this.responseBody = responseBody;
  }

  public Map<String, String> getResponseHeaders() {
    return responseHeaders;
  }

  public void setResponseHeaders(Map<String, String> responseHeaders) {
    this.responseHeaders = responseHeaders;
  }
}