package pl.merito.dentacare.controller;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.test.web.servlet.MockMvc;

import java.time.LocalDate;

import static org.hamcrest.Matchers.containsString;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.flash;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.model;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.redirectedUrlPattern;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.view;

/** Testy warstwy web: cała aplikacja z danymi startowymi, żądania wysyłane przez MockMvc. */
@SpringBootTest
@AutoConfigureMockMvc
class WizytaControllerTest {

    @Autowired
    private MockMvc mvc;

    @Test
    void listaWizytWyswietlaDaneStartowe() throws Exception {
        mvc.perform(get("/wizyty"))
                .andExpect(status().isOk())
                .andExpect(view().name("wizyty/lista"))
                .andExpect(content().string(containsString("Kowalski")));
    }

    @Test
    void wyszukiwanieFiltrujeListe() throws Exception {
        mvc.perform(get("/wizyty").param("q", "wójcik"))
                .andExpect(status().isOk())
                .andExpect(content().string(containsString("Wójcik")))
                .andExpect(content().string(org.hamcrest.Matchers.not(containsString("Lewandowska"))));
    }

    @Test
    void niepoprawnyFormularzWracaZBledami() throws Exception {
        mvc.perform(post("/wizyty/nowa")
                        .param("pacjentImie", "")
                        .param("pacjentNazwisko", "Nowak")
                        .param("telefon", "123")
                        .param("data", LocalDate.now().plusDays(1).toString())
                        .param("godzina", "10:00")
                        .param("zabieg", "Przegląd")
                        .param("status", "ZAPLANOWANA")
                        .param("dentystaId", "1"))
                .andExpect(status().isOk())
                .andExpect(view().name("wizyty/formularz"))
                .andExpect(model().attributeHasFieldErrors("wizytaForm", "pacjentImie", "telefon"))
                .andExpect(content().string(containsString("Telefon musi składać się z 9 cyfr.")));
    }

    @Test
    void poprawnyFormularzZapisujeIPrzekierowuje() throws Exception {
        mvc.perform(post("/wizyty/nowa")
                        .param("pacjentImie", "Zofia")
                        .param("pacjentNazwisko", "Mazur")
                        .param("telefon", "605123456")
                        .param("data", LocalDate.now().plusDays(2).toString())
                        .param("godzina", "11:15")
                        .param("zabieg", "Wybielanie")
                        .param("status", "ZAPLANOWANA")
                        .param("dentystaId", "2"))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrlPattern("/wizyty/*"))
                .andExpect(flash().attribute("komunikat", "Dodano nową wizytę."));
    }

    @Test
    void nieistniejacaWizytaDajeStrone404() throws Exception {
        mvc.perform(get("/wizyty/999"))
                .andExpect(status().isNotFound())
                .andExpect(view().name("bledy/404"));
        mvc.perform(get("/wizyty/abc"))
                .andExpect(status().isNotFound());
    }
}
