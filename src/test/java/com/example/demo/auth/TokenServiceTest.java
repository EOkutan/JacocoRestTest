package com.example.demo.auth;

import com.example.demo.support.ApiTestSupport;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.security.oauth2.jwt.JwtDecoder;

import java.time.Duration;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

/** Üretilen JWT'nin içeriğini doğrular. */
class TokenServiceTest extends ApiTestSupport {

    @Autowired
    TokenService tokenService;

    @Autowired
    JwtDecoder jwtDecoder;

    @Test
    void tokenKullaniciAdiRolVeSureIcerir() {
        var auth = UsernamePasswordAuthenticationToken.authenticated(
                "ayse", null, List.of(new SimpleGrantedAuthority("ROLE_ADMIN")));

        TokenResponse response = tokenService.createToken(auth);
        Jwt jwt = jwtDecoder.decode(response.accessToken());

        assertThat(jwt.getSubject()).isEqualTo("ayse");
        assertThat(jwt.getClaimAsStringList("roles")).containsExactly("ADMIN");
        assertThat(jwt.getClaimAsString("iss")).isEqualTo("demo7");
        assertThat(Duration.between(jwt.getIssuedAt(), jwt.getExpiresAt())).isEqualTo(Duration.ofMinutes(60));
    }
}
