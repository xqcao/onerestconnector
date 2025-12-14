package com.example.demo;

import io.camunda.connector.generator.java.annotation.TemplateProperty;
import io.camunda.connector.generator.java.annotation.TemplateProperty.PropertyType;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.util.Map;

public class RestConnectorRequest {

  @TemplateProperty(
      id = "url",
      label = "URL",
      description = "The REST API endpoint URL",
      group = "endpoint"
  )
  @NotBlank
  private String url;

  @TemplateProperty(
      id = "method",
      label = "HTTP Method",
      description = "The HTTP method (GET, POST, PUT, DELETE)",
      group = "endpoint",
      type = PropertyType.Dropdown,
      choices = {
          @TemplateProperty.DropdownPropertyChoice(label = "GET", value = "GET"),
          @TemplateProperty.DropdownPropertyChoice(label = "POST", value = "POST"),
          @TemplateProperty.DropdownPropertyChoice(label = "PUT", value = "PUT"),
          @TemplateProperty.DropdownPropertyChoice(label = "DELETE", value = "DELETE")
      }
  )
  @NotBlank
  private String method;

  @TemplateProperty(
      id = "headers",
      label = "Headers",
      description = "HTTP headers as key-value pairs",
      group = "endpoint",
      type = PropertyType.Text
  )
  private Map<String, String> headers;

  @TemplateProperty(
      id = "payload",
      label = "Payload",
      description = "JSON payload for POST/PUT requests",
      group = "endpoint",
      type = PropertyType.Text,
      optional = true
  )
  private String payload;

  // Getters and setters
  public String getUrl() {
    return url;
  }

  public void setUrl(String url) {
    this.url = url;
  }

  public String getMethod() {
    return method;
  }

  public void setMethod(String method) {
    this.method = method;
  }

  public Map<String, String> getHeaders() {
    return headers;
  }

  public void setHeaders(Map<String, String> headers) {
    this.headers = headers;
  }

  public String getPayload() {
    return payload;
  }

  public void setPayload(String payload) {
    this.payload = payload;
  }
}