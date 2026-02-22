package com.itm.space.testingservice.initializer;

import dasniko.testcontainers.keycloak.KeycloakContainer;
import org.springframework.boot.test.util.TestPropertyValues;
import org.springframework.context.ApplicationContextInitializer;
import org.springframework.context.ConfigurableApplicationContext;
import org.testcontainers.junit.jupiter.Container;
import org.testcontainers.junit.jupiter.Testcontainers;

@Testcontainers
public class KeycloakInitializer implements ApplicationContextInitializer<ConfigurableApplicationContext> {

  private static final String KEYCLOAK_IMAGE_NAME = "quay.io/keycloak/keycloak:26.0.7";

  @Container
  public static final KeycloakContainer container = new KeycloakContainer(KEYCLOAK_IMAGE_NAME)
      .withExposedPorts(8080)
      .withEnv("KC_BOOTSTRAP_ADMIN_USERNAME", "admin")
      .withEnv("KC_BOOTSTRAP_ADMIN_PASSWORD", "admin")
      .withRealmImportFile("/keycloak/realm-export.json");

  @Override
  public void initialize(ConfigurableApplicationContext applicationContext) {
    container.start();

    TestPropertyValues.of(
        "spring.security.oauth2.resourceserver.jwt.jwk-set-uri=http://" + container.getHost() + ":"
            + container.getHttpPort() + "/realms/itm-platform-dev/protocol/openid-connect/certs",
        "spring.security.oauth2.resourceserver.jwt.issuer-uri=http://" + container.getHost() + ":"
            + container.getHttpPort() + "/realms/itm-platform-dev",
        "keycloak.serverUrl=http://" + container.getHost() + ":" + container.getHttpPort()
    ).applyTo(applicationContext.getEnvironment());
  }

}
