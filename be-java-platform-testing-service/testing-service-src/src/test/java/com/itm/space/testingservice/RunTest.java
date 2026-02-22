package com.itm.space.testingservice;

import static com.itm.space.testingservice.initializer.KafkaInitializer.kafkaContainer;
import static com.itm.space.testingservice.initializer.PostgresInitializer.postgreSQLContainer;
import org.junit.jupiter.api.Test;

class RunTest extends BaseIntegrationTest {

  @Test
  void postgreSQLContainerIsRunning() {
    postgreSQLContainer.isRunning();
  }

  @Test
  void kafkaContainerIsRunning() {
    kafkaContainer.isRunning();
  }
}