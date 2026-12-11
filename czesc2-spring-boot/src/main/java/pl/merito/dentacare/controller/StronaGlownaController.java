package pl.merito.dentacare.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/** Pierwszy kontroler Spring MVC – strona główna aplikacji. */
@Controller
public class StronaGlownaController {

    private static final DateTimeFormatter FORMAT = DateTimeFormatter.ofPattern("dd.MM.yyyy HH:mm");

    @GetMapping("/")
    public String stronaGlowna(Model model) {
        // dane dla widoku trafiają do modelu, a metoda zwraca nazwę szablonu (templates/index.html)
        model.addAttribute("czas", LocalDateTime.now().format(FORMAT));
        return "index";
    }
}
