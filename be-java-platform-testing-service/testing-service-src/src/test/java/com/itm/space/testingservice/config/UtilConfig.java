package com.itm.space.testingservice.config;


import com.itm.space.testingservice.initializer.KeycloakInitializer;
import com.itm.space.testingservice.util.AuthUtil;
import org.springframework.boot.test.context.TestConfiguration;
import org.springframework.context.annotation.Bean;

@TestConfiguration
public class UtilConfig {
  private static final String REALM = "itm-platform-dev";
  private static final String CLIENT_ID = "frontend";
  private static final String CLIENT_SECRET = "z0E6Cruf5PuJ98z9R9q54bTPsQoVWq8j";
  private static final String DEFAULT_PASSWORD = "1234";

  @Bean
  public AuthUtil authUtil() {
    String keycloakUrl = KeycloakInitializer.container.getAuthServerUrl();
    return new AuthUtil(keycloakUrl, REALM, CLIENT_ID, CLIENT_SECRET, DEFAULT_PASSWORD);
  }
}