package io.github.ratnakumar16.tasks;

import io.github.ratnakumar16.tasks.security.JwtService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import static org.junit.jupiter.api.Assertions.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
class TaskApiTest {
    @Autowired private MockMvc mvc;
    @Autowired private JwtService jwtService;

    @Test
    void createsListsAndUpdatesTask() throws Exception {
        mvc.perform(post("/api/tasks")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"title\":\"Write JUnit tests\",\"description\":\"Cover TaskController\"}"))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.title").value("Write JUnit tests"))
                .andExpect(jsonPath("$.status").value("TODO"));

        mvc.perform(get("/api/tasks"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].title").value("Write JUnit tests"));
    }

    @Test
    void rejectsBlankTitleValidation() throws Exception {
        mvc.perform(post("/api/tasks")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"title\":\"   \"}"))
                .andExpect(status().isBadRequest());
    }

    @Test
    void signsAndParsesJwtToken() {
        String token = jwtService.generateToken("ratna");
        assertEquals("ratna", jwtService.extractUsername(token));
    }
}
