package com.example.demo;

import io.camunda.connector.runtime.test.outbound.OutboundConnectorContextBuilder;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.AfterEach;
import java.util.Map;
import static org.assertj.core.api.Assertions.assertThat;
import com.github.tomakehurst.wiremock.WireMockServer;
import com.github.tomakehurst.wiremock.client.WireMock;
import static com.github.tomakehurst.wiremock.client.WireMock.*;

class RestConnectorFunctionTest {

  private WireMockServer wireMockServer;

  @BeforeEach
  void setUp() {
    wireMockServer = new WireMockServer(8080);
    wireMockServer.start();
    WireMock.configureFor("localhost", 8080);
  }

  @AfterEach
  void tearDown() {
    wireMockServer.stop();
  }

  @Test
  void shouldExecuteConnectorWithValidData() throws Exception {
    // given
    stubFor(get(urlEqualTo("/get"))
        .willReturn(aResponse()
            .withStatus(200)
            .withHeader("Content-Type", "application/json")
            .withBody("{\"url\": \"http://localhost:8080/get\", \"headers\": {\"Accept\": \"application/json\"}}")));

    var function = new RestConnectorFunction();
    var context = OutboundConnectorContextBuilder.create()
        .variables(Map.of(
            "url", "http://localhost:8080/get",
            "method", "GET",
            "headers", Map.of("Accept", "application/json")
        ))
        .build();

    // when
    var result = (RestConnectorResponse) function.execute(context);

    // then
    assertThat(result).isNotNull();
    assertThat(result.getStatusCode()).isEqualTo(200);
    assertThat(result.getResponseBody()).isNotNull();
  }

  @Test
  void shouldExecutePostWithPayload() throws Exception {
    // given
    stubFor(post(urlEqualTo("/post"))
        .willReturn(aResponse()
            .withStatus(200)
            .withHeader("Content-Type", "application/json")
            .withBody("{\"data\": {\"key\": \"value\"}, \"url\": \"http://localhost:8080/post\"}")));

    var function = new RestConnectorFunction();
    var context = OutboundConnectorContextBuilder.create()
        .variables(Map.of(
            "url", "http://localhost:8080/post",
            "method", "POST",
            "headers", Map.of("Content-Type", "application/json"),
            "payload", "{\"key\": \"value\"}"
        ))
        .build();

    // when
    var result = (RestConnectorResponse) function.execute(context);

    // then
    assertThat(result).isNotNull();
    assertThat(result.getStatusCode()).isEqualTo(200);
    assertThat(result.getResponseBody()).contains("value");
  }
}