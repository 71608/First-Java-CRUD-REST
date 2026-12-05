package pl.vistula.crud;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.annotation.DirtiesContext;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
@DirtiesContext(classMode = DirtiesContext.ClassMode.AFTER_EACH_TEST_METHOD)
class CustomerControllerTest {

    @Autowired
    private MockMvc mvc;

    @Test
    void getAllReturns200() throws Exception {
        mvc.perform(get("/api/customers"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(3));
    }

    @Test
    void unknownIdReturns404() throws Exception {
        mvc.perform(get("/api/customers/999")).andExpect(status().isNotFound());
    }

    @Test
    void createReturns201() throws Exception {
        mvc.perform(post("/api/customers")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"firstName\":\"Ewa\",\"lastName\":\"Nowak\",\"email\":\"ewa@example.com\"}"))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").exists());
    }

    @Test
    void invalidCreateReturns400() throws Exception {
        mvc.perform(post("/api/customers")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"firstName\":\"\",\"lastName\":\"X\",\"email\":\"bad\"}"))
                .andExpect(status().isBadRequest());
    }

    @Test
    void updateReturns200() throws Exception {
        mvc.perform(put("/api/customers/1")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"firstName\":\"Jan\",\"lastName\":\"Kowal\",\"email\":\"jan@example.com\"}"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.firstName").value("Jan"));
    }

    @Test
    void deleteReturns204ThenGet404() throws Exception {
        mvc.perform(delete("/api/customers/1")).andExpect(status().isNoContent());
        mvc.perform(get("/api/customers/1")).andExpect(status().isNotFound());
    }

    @Test
    void filterByName() throws Exception {
        mvc.perform(get("/api/customers").param("name", "John"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(2));
    }

    @Test
    void infoEndpoint() throws Exception {
        mvc.perform(get("/api/info"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.studentId").exists())
                .andExpect(jsonPath("$.applicationName").value("First-Java-CRUD-REST"))
                .andExpect(jsonPath("$.version").exists());
    }
}
