package com.example.demo.user;

import com.example.demo.support.ApiTestSupport;
import org.junit.jupiter.api.Test;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

/** GET /api/users/me */
class UserControllerTest extends ApiTestSupport {

    @Test
    void userKendiBilgileriniGorur() throws Exception {
        mvc.perform(get("/api/users/me").header("Authorization", bearer(userToken())))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.username").value("ogrenci1"))
                .andExpect(jsonPath("$.role").value("USER"));
    }

    @Test
    void adminKendiBilgileriniGorur() throws Exception {
        mvc.perform(get("/api/users/me").header("Authorization", bearer(adminToken())))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.username").value(ADMIN_USERNAME))
                .andExpect(jsonPath("$.role").value("ADMIN"));
    }

    @Test
    void tokenYoksa401Doner() throws Exception {
        mvc.perform(get("/api/users/me"))
                .andExpect(status().isUnauthorized());
    }
}
