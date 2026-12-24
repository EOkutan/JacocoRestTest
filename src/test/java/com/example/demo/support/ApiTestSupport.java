package com.example.demo.support;

import com.example.demo.user.AppUser;
import com.example.demo.user.Role;
import com.example.demo.user.UserRepository;
import com.jayway.jsonpath.JsonPath;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.http.MediaType;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.transaction.annotation.Transactional;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

/**
 * Tüm uygulamayı (gerçek güvenlik zinciri + H2) ayağa kaldırır.
 * Her test kendi transaction'ında çalışır ve sonunda geri alınır.
 */
@SpringBootTest
@AutoConfigureMockMvc
@Transactional
public abstract class ApiTestSupport {

    protected static final String ADMIN_USERNAME = "admin";
    protected static final String ADMIN_PASSWORD = "admin123";
    protected static final String USER_PASSWORD = "secret123";

    @Autowired
    protected MockMvc mvc;

    @Autowired
    protected UserRepository users;

    @Autowired
    protected PasswordEncoder passwordEncoder;

    protected AppUser createUser(String username, Role role) {
        return users.save(new AppUser(username, passwordEncoder.encode(USER_PASSWORD), role));
    }

    /** Gerçek /api/auth/login uç noktasından token alır. */
    protected String login(String username, String password) throws Exception {
        String body = mvc.perform(post("/api/auth/login")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(json("username", username, "password", password)))
                .andExpect(status().isOk())
                .andReturn().getResponse().getContentAsString();
        return JsonPath.read(body, "$.accessToken");
    }

    protected String adminToken() throws Exception {
        return login(ADMIN_USERNAME, ADMIN_PASSWORD);
    }

    protected String userToken() throws Exception {
        createUser("ogrenci1", Role.USER);
        return login("ogrenci1", USER_PASSWORD);
    }

    protected static String bearer(String token) {
        return "Bearer " + token;
    }

    /** Basit JSON nesnesi üretir: json("a", "1", "b", "2") -> {"a":"1","b":"2"} */
    protected static String json(String... keyValues) {
        StringBuilder sb = new StringBuilder("{");
        for (int i = 0; i < keyValues.length; i += 2) {
            if (i > 0) sb.append(',');
            sb.append('"').append(keyValues[i]).append("\":");
            String v = keyValues[i + 1];
            sb.append(v == null ? "null" : '"' + v.replace("\"", "\\\"") + '"');
        }
        return sb.append('}').toString();
    }
}
