package com.itm.space.testingservice;

import com.github.database.rider.core.api.configuration.DBUnit;
import com.github.database.rider.spring.api.DBRider;
import com.itm.space.testingservice.config.UtilConfig;
import com.itm.space.testingservice.initializer.KafkaInitializer;
import com.itm.space.testingservice.initializer.KeycloakInitializer;
import com.itm.space.testingservice.initializer.PostgresInitializer;
import com.itm.space.testingservice.util.AuthUtil;
import com.itm.space.testingservice.util.TestConsumerService;
import com.itm.space.testingservice.util.TestProducerService;
import org.junit.jupiter.api.extension.ExtendWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.reactive.AutoConfigureWebTestClient;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.context.annotation.Import;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.context.ContextConfiguration;
import org.springframework.test.context.junit.jupiter.SpringExtension;
import org.springframework.test.web.reactive.server.WebTestClient;
import org.springframework.test.web.servlet.MockMvc;
import org.testcontainers.junit.jupiter.Testcontainers;

@ExtendWith(SpringExtension.class)
@Testcontainers
@ContextConfiguration(initializers = {
    PostgresInitializer.class, KafkaInitializer.class, KeycloakInitializer.class
})
@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
@Import(UtilConfig.class)
@DBRider
@DBUnit(caseSensitiveTableNames = true, schema = "public")
@AutoConfigureMockMvc
@AutoConfigureWebTestClient
@ActiveProfiles("test")
public abstract class BaseIntegrationTest {

  @Autowired
  protected MockMvc mockMvc;

  @Autowired
  protected TestConsumerService testConsumerService;

  @Autowired
  protected TestProducerService testProducerService;

  @Autowired
  protected WebTestClient webTestClient;

  @Autowired
  protected AuthUtil authUtil;

}