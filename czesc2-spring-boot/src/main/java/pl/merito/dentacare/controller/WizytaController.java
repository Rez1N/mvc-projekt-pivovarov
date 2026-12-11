package pl.merito.dentacare.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.server.ResponseStatusException;
import pl.merito.dentacare.model.StatusWizyty;
import pl.merito.dentacare.model.Wizyta;
import pl.merito.dentacare.service.DentystaService;
import pl.merito.dentacare.service.WizytaService;

import static org.springframework.http.HttpStatus.NOT_FOUND;

/** Kontroler wizyt – lista i szczegóły. */
@Controller
@RequestMapping("/wizyty")
public class WizytaController {

    private final WizytaService wizytaService;
    private final DentystaService dentystaService;

    public WizytaController(WizytaService wizytaService, DentystaService dentystaService) {
        this.wizytaService = wizytaService;
        this.dentystaService = dentystaService;
    }

    @GetMapping
    public String lista(@RequestParam(required = false) String q,
                        @RequestParam(required = false) Long dentystaId,
                        @RequestParam(required = false) StatusWizyty status,
                        Model model) {
        model.addAttribute("wizyty", wizytaService.szukaj(q, dentystaId, status));
        model.addAttribute("dentysci", dentystaService.wszyscy());
        model.addAttribute("statusy", StatusWizyty.values());
        return "wizyty/lista";
    }

    @GetMapping("/{id}")
    public String szczegoly(@PathVariable Long id, Model model) {
        Wizyta wizyta = wizytaService.znajdz(id)
                .orElseThrow(() -> new ResponseStatusException(NOT_FOUND, "Nie znaleziono wizyty o id " + id));
        model.addAttribute("wizyta", wizyta);
        return "wizyty/szczegoly";
    }
}
