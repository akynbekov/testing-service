package com.itm.space.testingservice.controller;

import com.itm.space.testingservice.BaseIntegrationTest;
import com.itm.space.testingservice.constant.ApiConstant;
import com.itm.space.testingservice.model.request.ExampleRequest;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.http.MediaType;
import org.springframework.security.test.context.support.WithMockUser;

class ExampleControllerTest extends BaseIntegrationTest {

  @Test
  @DisplayName("Тест на получение ответа - 200")
  @WithMockUser
  void exampleRequestTest() {
    webTestClient.post()
        .uri(ApiConstant.EXAMPLE_URL)
        .accept(MediaType.APPLICATION_JSON)
        .bodyValue(new ExampleRequest("test"))
        .exchange()
        .expectStatus().isOk()
        .expectBody()
        .jsonPath("$.message").isEqualTo("Example response: test");
  }
}
