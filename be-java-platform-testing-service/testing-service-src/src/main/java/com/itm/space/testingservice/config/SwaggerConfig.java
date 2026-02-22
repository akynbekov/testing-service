package com.itm.space.testingservice.config;

import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.enums.SecuritySchemeType;
import io.swagger.v3.oas.annotations.info.Info;
import io.swagger.v3.oas.annotations.security.OAuthFlow;
import io.swagger.v3.oas.annotations.security.OAuthFlows;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.security.SecurityScheme;
import org.springframework.context.annotation.Configuration;

@Configuration
@OpenAPIDefinition(
    info = @Info(
        title = "Testing Service",
        description = "Сервис, который управляет тестированием на платформе.",
        version = "${spring.application.version}"
    ),
    security = @SecurityRequirement(name = "keycloak_oauth_scheme")
)
@SecurityScheme(
    name = "keycloak_oauth_scheme",
    type = SecuritySchemeType.OAUTH2,
    flows = @OAuthFlows(
        password = @OAuthFlow(
            tokenUrl = "${keycloak.frontendUrl}/protocol/openid-connect/token",
            refreshUrl = "${keycloak.frontendUrl}/protocol/openid-connect/token"
        )
    )
)
public class SwaggerConfig {
}