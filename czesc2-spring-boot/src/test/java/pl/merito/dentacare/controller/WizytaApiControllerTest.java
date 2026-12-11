package pl.merito.dentacare.controller;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import static org.hamcrest.Matchers.hasSize;
import static org.hamcrest.Matchers.greaterThanOrEqualTo;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

/** Test kontrolera REST: odpowiedź w formacie JSON. */
@SpringBootTest
@AutoConfigureMockMvc
class WizytaApiControllerTest {

    @Autowired
    private MockMvc mvc;

    @Test
    void apiZwracaWizytyJakoJson() throws Exception {
        mvc.perform(get("/api/wizyty"))
                .andExpect(status().isOk())
                .andExpect(content().contentTypeCompatibleWith(MediaType.APPLICATION_JSON))
                .andExpect(jsonPath("$", hasSize(greaterThanOrEqualTo(5))))
                .andExpect(jsonPath("$[0].pacjent").exists())
                .andExpect(jsonPath("$[0].dentysta").exists());
    }

    @Test
    void apiFiltrujeWizytyParametremQ() throws Exception {
        mvc.perform(get("/api/wizyty").param("q", "kowal"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$", hasSize(1)))
                .andExpect(jsonPath("$[0].pacjent").value("Jan Kowalski"))
                .andExpect(jsonPath("$[0].status").value("Zaplanowana"));
    }
}
