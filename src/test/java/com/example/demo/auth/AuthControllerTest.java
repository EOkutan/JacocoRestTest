package com.example.demo.auth;

import com.example.demo.support.ApiTestSupport;
import com.example.demo.user.Role;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.springframework.http.MediaType;

import static org.assertj.core.api.Assertions.assertThat;
import static org.hamcrest.Matchers.notNullValue;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

class AuthControllerTest extends ApiTestSupport {

    @Nested
    class Register {

        @Test
        void yeniKullaniciUserRoluyleOlusturulur() throws Exception {
            mvc.perform(post("/api/auth/register")
                            .contentType(MediaType.APPLICATION_JSON)
                            .content(json("username", "ayse", "password", "parola123")))
                    .andExpect(status().isCreated())
                    .andExpect(jsonPath("$.id").value(notNullValue()))
                    .andExpect(jsonPath("$.username").value("ayse"))
                    .andExpect(jsonPath("$.role").value("USER"))
                    .andExpect(jsonPath("$.password").doesNotExist());

            var saved = users.findByUsername("ayse").orElseThrow();
            assertThat(saved.getPassword()).isNotEqualTo("parola123"); // şifre hash'lenmiş olmalı
            assertThat(passwordEncoder.matches("parola123", saved.getPassword())).isTrue();
        }

        @Test
        void ayniKullaniciAdi409Doner() throws Exception {
            createUser("mehmet", Role.USER);

            mvc.perform(post("/api/auth/register")
                            .contentType(MediaType.APPLICATION_JSON)
                            .content(json("username", "mehmet", "password", "parola123")))
                    .andExpect(status().isConflict());
        }

        @Test
        void gecersizIstek400Doner() throws Exception {
            mvc.perform(post("/api/auth/register")
                            .contentType(MediaType.APPLICATION_JSON)
                            .content(json("username", "ab", "password", "123")))
                    .andExpect(status().isBadRequest())
                    .andExpect(jsonPath("$.errors.username").exists())
                    .andExpect(jsonPath("$.errors.password").exists());
        }
    }

    @Nested
    class Login {

        @Test
        void dogruBilgilerleTokenDoner() throws Exception {
            createUser("zeynep", Role.USER);

            mvc.perform(post("/api/auth/login")
                            .contentType(MediaType.APPLICATION_JSON)
                            .content(json("username", "zeynep", "password", USER_PASSWORD)))
                    .andExpect(status().isOk())
                    .andExpect(jsonPath("$.accessToken").value(notNullValue()))
                    .andExpect(jsonPath("$.tokenType").value("Bearer"))
                    .andExpect(jsonPath("$.expiresIn").value(3600));
        }

        @Test
        void alinanTokenKorumaliUcNoktadaCalisir() throws Exception {
            String token = adminToken();

            mvc.perform(get("/api/users/me").header("Authorization", bearer(token)))
                    .andExpect(status().isOk())
                    .andExpect(jsonPath("$.username").value(ADMIN_USERNAME));
        }

        @Test
        void yanlisSifre401Doner() throws Exception {
            createUser("zeynep", Role.USER);

            mvc.perform(post("/api/auth/login")
                            .contentType(MediaType.APPLICATION_JSON)
                            .content(json("username", "zeynep", "password", "yanlis")))
                    .andExpect(status().isUnauthorized());
        }

        @Test
        void olmayanKullanici401Doner() throws Exception {
            mvc.perform(post("/api/auth/login")
                            .contentType(MediaType.APPLICATION_JSON)
                            .content(json("username", "yok", "password", "herhangi")))
                    .andExpect(status().isUnauthorized());
        }

        @Test
        void bosAlanlar400Doner() throws Exception {
            mvc.perform(post("/api/auth/login")
                            .contentType(MediaType.APPLICATION_JSON)
                            .content(json("username", "", "password", "")))
                    .andExpect(status().isBadRequest())
                    .andExpect(jsonPath("$.errors.username").exists())
                    .andExpect(jsonPath("$.errors.password").exists());
        }
    }

    @Nested
    class TokenValidation {

        @Test
        void bozukToken401Doner() throws Exception {
            mvc.perform(get("/api/users/me").header("Authorization", bearer("bu.gecerli.degil")))
                    .andExpect(status().isUnauthorized());
        }

        @Test
        void imzasiDegistirilmisToken401Doner() throws Exception {
            String token = adminToken();
            String tampered = token.substring(0, token.lastIndexOf('.') + 1) + "AAAA" + token.substring(token.lastIndexOf('.') + 5);

            mvc.perform(get("/api/users/me").header("Authorization", bearer(tampered)))
                    .andExpect(status().isUnauthorized());
        }
    }
}
