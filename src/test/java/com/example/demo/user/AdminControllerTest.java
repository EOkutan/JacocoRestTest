package com.example.demo.user;

import com.example.demo.support.ApiTestSupport;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.springframework.http.MediaType;

import static org.assertj.core.api.Assertions.assertThat;
import static org.hamcrest.Matchers.hasItems;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

/** /api/admin/users — yalnızca ADMIN. */
class AdminControllerTest extends ApiTestSupport {

    @Nested
    class ListUsers {

        @Test
        void adminTumKullanicilariListeler() throws Exception {
            createUser("ali", Role.USER);

            mvc.perform(get("/api/admin/users").header("Authorization", bearer(adminToken())))
                    .andExpect(status().isOk())
                    .andExpect(jsonPath("$[*].username", hasItems("admin", "ali")))
                    .andExpect(jsonPath("$[*].password").doesNotExist());
        }

        @Test
        void user403Alir() throws Exception {
            mvc.perform(get("/api/admin/users").header("Authorization", bearer(userToken())))
                    .andExpect(status().isForbidden());
        }

        @Test
        void tokenYoksa401Doner() throws Exception {
            mvc.perform(get("/api/admin/users"))
                    .andExpect(status().isUnauthorized());
        }
    }

    @Nested
    class ChangeRole {

        @Test
        void adminKullaniciyiAdminYapabilir() throws Exception {
            AppUser ali = createUser("ali", Role.USER);

            mvc.perform(put("/api/admin/users/{id}/role", ali.getId())
                            .header("Authorization", bearer(adminToken()))
                            .contentType(MediaType.APPLICATION_JSON)
                            .content(json("role", "ADMIN")))
                    .andExpect(status().isOk())
                    .andExpect(jsonPath("$.role").value("ADMIN"));

            assertThat(users.findById(ali.getId()).orElseThrow().getRole()).isEqualTo(Role.ADMIN);
        }

        @Test
        void terfiEdenKullaniciYeniTokenlaAdminUcNoktasinaErisir() throws Exception {
            AppUser ali = createUser("ali", Role.USER);
            mvc.perform(put("/api/admin/users/{id}/role", ali.getId())
                            .header("Authorization", bearer(adminToken()))
                            .contentType(MediaType.APPLICATION_JSON)
                            .content(json("role", "ADMIN")))
                    .andExpect(status().isOk());

            mvc.perform(get("/api/admin/users").header("Authorization", bearer(login("ali", USER_PASSWORD))))
                    .andExpect(status().isOk());
        }

        @Test
        void olmayanKullanici404Doner() throws Exception {
            mvc.perform(put("/api/admin/users/{id}/role", 99999)
                            .header("Authorization", bearer(adminToken()))
                            .contentType(MediaType.APPLICATION_JSON)
                            .content(json("role", "ADMIN")))
                    .andExpect(status().isNotFound());
        }

        @Test
        void rolBosIse400Doner() throws Exception {
            AppUser ali = createUser("ali", Role.USER);

            mvc.perform(put("/api/admin/users/{id}/role", ali.getId())
                            .header("Authorization", bearer(adminToken()))
                            .contentType(MediaType.APPLICATION_JSON)
                            .content("{}"))
                    .andExpect(status().isBadRequest());
        }

        @Test
        void userBaskasininRolunuDegistiremez() throws Exception {
            AppUser ali = createUser("ali", Role.USER);

            mvc.perform(put("/api/admin/users/{id}/role", ali.getId())
                            .header("Authorization", bearer(userToken()))
                            .contentType(MediaType.APPLICATION_JSON)
                            .content(json("role", "ADMIN")))
                    .andExpect(status().isForbidden());

            assertThat(users.findById(ali.getId()).orElseThrow().getRole()).isEqualTo(Role.USER);
        }

        @Test
        void tokenYoksa401Doner() throws Exception {
            mvc.perform(put("/api/admin/users/{id}/role", 1)
                            .contentType(MediaType.APPLICATION_JSON)
                            .content(json("role", "ADMIN")))
                    .andExpect(status().isUnauthorized());
        }
    }
}
