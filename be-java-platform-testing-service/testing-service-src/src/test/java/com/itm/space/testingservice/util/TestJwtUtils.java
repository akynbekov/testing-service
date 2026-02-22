package com.itm.space.testingservice.util;

import java.time.Instant;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.security.oauth2.server.resource.authentication.JwtAuthenticationToken;

public class TestJwtUtils {
  public static JwtAuthenticationToken createAdminAuthentication() {
    Jwt jwt = Jwt.withTokenValue("test-token")
        .header("alg", "none")
        .claim("sub", "test-user")
        .claim("user_id", "123")
        .claim("realm_access", Map.of("roles", List.of("ADMIN")))
        .issuedAt(Instant.now())
        .expiresAt(Instant.now().plusSeconds(300))
        .build();

    return new JwtAuthenticationToken(
        jwt,
        Collections.singletonList(new SimpleGrantedAuthority("ROLE_ADMIN"))
    );
  }
}
