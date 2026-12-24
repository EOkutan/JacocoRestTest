package com.example.demo.student;

import com.example.demo.support.ApiTestSupport;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;

import static org.assertj.core.api.Assertions.assertThat;
import static org.hamcrest.Matchers.hasSize;
import static org.hamcrest.Matchers.notNullValue;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.header;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

/** /api/students — GET: USER+ADMIN, POST/PUT/DELETE: yalnızca ADMIN. */
class StudentControllerTest extends ApiTestSupport {

    @Autowired
    StudentRepository students;

    Student existing;

    @BeforeEach
    void setUp() {
        existing = students.save(new Student("2024001", "Ayşe", "Yılmaz", "ayse@okul.edu.tr"));
    }

    private static String studentJson(String number, String first, String last, String email) {
        return json("studentNumber", number, "firstName", first, "lastName", last, "email", email);
    }

    @Nested
    class ListStudents {

        @Test
        void userListeyiGorur() throws Exception {
            mvc.perform(get("/api/students").header("Authorization", bearer(userToken())))
                    .andExpect(status().isOk())
                    .andExpect(jsonPath("$", hasSize(1)))
                    .andExpect(jsonPath("$[0].studentNumber").value("2024001"));
        }

        @Test
        void adminListeyiGorur() throws Exception {
            mvc.perform(get("/api/students").header("Authorization", bearer(adminToken())))
                    .andExpect(status().isOk())
                    .andExpect(jsonPath("$", hasSize(1)));
        }

        @Test
        void tokenYoksa401Doner() throws Exception {
            mvc.perform(get("/api/students"))
                    .andExpect(status().isUnauthorized());
        }
    }

    @Nested
    class GetStudent {

        @Test
        void userTekOgrenciyiGorur() throws Exception {
            mvc.perform(get("/api/students/{id}", existing.getId()).header("Authorization", bearer(userToken())))
                    .andExpect(status().isOk())
                    .andExpect(jsonPath("$.firstName").value("Ayşe"))
                    .andExpect(jsonPath("$.email").value("ayse@okul.edu.tr"));
        }

        @Test
        void olmayanOgrenci404Doner() throws Exception {
            mvc.perform(get("/api/students/{id}", 99999).header("Authorization", bearer(userToken())))
                    .andExpect(status().isNotFound())
                    .andExpect(jsonPath("$.detail").value("Öğrenci bulunamadı: 99999"));
        }

        @Test
        void tokenYoksa401Doner() throws Exception {
            mvc.perform(get("/api/students/{id}", existing.getId()))
                    .andExpect(status().isUnauthorized());
        }
    }

    @Nested
    class CreateStudent {

        @Test
        void adminOgrenciEkler() throws Exception {
            mvc.perform(post("/api/students")
                            .header("Authorization", bearer(adminToken()))
                            .contentType(MediaType.APPLICATION_JSON)
                            .content(studentJson("2024002", "Mehmet", "Kaya", "mehmet@okul.edu.tr")))
                    .andExpect(status().isCreated())
                    .andExpect(header().string("Location", org.hamcrest.Matchers.startsWith("/api/students/")))
                    .andExpect(jsonPath("$.id").value(notNullValue()))
                    .andExpect(jsonPath("$.studentNumber").value("2024002"));

            assertThat(students.existsByStudentNumber("2024002")).isTrue();
        }

        @Test
        void user403Alir() throws Exception {
            mvc.perform(post("/api/students")
                            .header("Authorization", bearer(userToken()))
                            .contentType(MediaType.APPLICATION_JSON)
                            .content(studentJson("2024002", "Mehmet", "Kaya", "mehmet@okul.edu.tr")))
                    .andExpect(status().isForbidden());

            assertThat(students.existsByStudentNumber("2024002")).isFalse();
        }

        @Test
        void tokenYoksa401Doner() throws Exception {
            mvc.perform(post("/api/students")
                            .contentType(MediaType.APPLICATION_JSON)
                            .content(studentJson("2024002", "Mehmet", "Kaya", "mehmet@okul.edu.tr")))
                    .andExpect(status().isUnauthorized());
        }

        @Test
        void gecersizVeri400Doner() throws Exception {
            mvc.perform(post("/api/students")
                            .header("Authorization", bearer(adminToken()))
                            .contentType(MediaType.APPLICATION_JSON)
                            .content(studentJson("", "Mehmet", "", "eposta-degil")))
                    .andExpect(status().isBadRequest())
                    .andExpect(jsonPath("$.errors.studentNumber").exists())
                    .andExpect(jsonPath("$.errors.lastName").exists())
                    .andExpect(jsonPath("$.errors.email").exists());
        }

        @Test
        void ayniOgrenciNumarasi409Doner() throws Exception {
            mvc.perform(post("/api/students")
                            .header("Authorization", bearer(adminToken()))
                            .contentType(MediaType.APPLICATION_JSON)
                            .content(studentJson("2024001", "Başka", "Biri", "baska@okul.edu.tr")))
                    .andExpect(status().isConflict());
        }
    }


}
