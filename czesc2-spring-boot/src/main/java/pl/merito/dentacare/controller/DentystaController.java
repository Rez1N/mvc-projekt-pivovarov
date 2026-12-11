package pl.merito.dentacare.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.server.ResponseStatusException;
import pl.merito.dentacare.model.Dentysta;
import pl.merito.dentacare.service.DentystaService;

import static org.springframework.http.HttpStatus.NOT_FOUND;

/** Kontroler dentystów – lista oraz dentysta z jego wizytami (relacja 1:N). */
@Controller
@RequestMapping("/dentysci")
public class DentystaController {

    private final DentystaService dentystaService;

    public DentystaController(DentystaService dentystaService) {
        this.dentystaService = dentystaService;
    }

    @GetMapping
    public String lista(Model model) {
        model.addAttribute("dentysci", dentystaService.wszyscy());
        return "dentysci/lista";
    }

    @GetMapping("/{id}")
    public String szczegoly(@PathVariable Long id, Model model) {
        Dentysta dentysta = dentystaService.znajdz(id)
                .orElseThrow(() -> new ResponseStatusException(NOT_FOUND, "Nie znaleziono dentysty o id " + id));
        model.addAttribute("dentysta", dentysta);
        model.addAttribute("wizyty", dentystaService.wizytyDentysty(id));
        return "dentysci/szczegoly";
    }
}
