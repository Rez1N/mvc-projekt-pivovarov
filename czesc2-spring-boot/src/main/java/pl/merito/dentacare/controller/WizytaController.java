package pl.merito.dentacare.controller;

import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import pl.merito.dentacare.model.StatusWizyty;
import pl.merito.dentacare.model.Wizyta;
import pl.merito.dentacare.model.WizytaForm;
import pl.merito.dentacare.service.BrakDanychException;
import pl.merito.dentacare.service.DentystaService;
import pl.merito.dentacare.service.WizytaService;
import pl.merito.dentacare.service.WizytaService.Sortowanie;

/**
 * Kontroler wizyt – pełny CRUD.
 * Po poprawnym zapisie stosowany jest wzorzec Post/Redirect/Get,
 * a komunikat dla użytkownika przekazywany jest jako atrybut flash.
 */
@Controller
@RequestMapping("/wizyty")
public class WizytaController {

    private static final String FORMULARZ = "wizyty/formularz";

    private final WizytaService wizytaService;
    private final DentystaService dentystaService;

    public WizytaController(WizytaService wizytaService, DentystaService dentystaService) {
        this.wizytaService = wizytaService;
        this.dentystaService = dentystaService;
    }

    /** Dane potrzebne w filtrach i polach wyboru – dodawane do modelu każdej akcji tego kontrolera. */
    @ModelAttribute
    public void wspolneDane(Model model) {
        model.addAttribute("dentysci", dentystaService.wszyscy());
        model.addAttribute("statusy", StatusWizyty.values());
    }

    @GetMapping
    public String lista(@RequestParam(required = false) String q,
                        @RequestParam(required = false) Long dentystaId,
                        @RequestParam(required = false) StatusWizyty status,
                        @RequestParam(defaultValue = "TERMIN") Sortowanie sort,
                        @RequestParam(defaultValue = "1") int strona,
                        Model model) {
        model.addAttribute("strona", wizytaService.szukaj(q, dentystaId, status, sort, strona));
        model.addAttribute("sort", sort);
        model.addAttribute("sortowania", Sortowanie.values());
        return "wizyty/lista";
    }

    @GetMapping("/{id}")
    public String szczegoly(@PathVariable Long id, Model model) {
        model.addAttribute("wizyta", pobierz(id));
        return "wizyty/szczegoly";
    }

    @GetMapping("/nowa")
    public String nowa(Model model) {
        model.addAttribute("wizytaForm", new WizytaForm());
        return FORMULARZ;
    }

    @PostMapping("/nowa")
    public String dodaj(@Valid @ModelAttribute WizytaForm wizytaForm, BindingResult bledy,
                        RedirectAttributes przekierowanie) {
        wizytaService.sprawdzReguly(wizytaForm, bledy);
        if (bledy.hasErrors()) {
            return FORMULARZ; // formularz z wpisanymi danymi i komunikatami błędów
        }
        Wizyta wizyta = wizytaService.zapisz(null, wizytaForm);
        przekierowanie.addFlashAttribute("komunikat", "Dodano nową wizytę.");
        return "redirect:/wizyty/" + wizyta.getId();
    }

    @GetMapping("/{id}/edytuj")
    public String edytuj(@PathVariable Long id, Model model) {
        model.addAttribute("wizytaForm", WizytaForm.z(pobierz(id)));
        model.addAttribute("id", id);
        return FORMULARZ;
    }

    @PostMapping("/{id}/edytuj")
    public String zapiszZmiany(@PathVariable Long id, @Valid @ModelAttribute WizytaForm wizytaForm,
                               BindingResult bledy, Model model, RedirectAttributes przekierowanie) {
        pobierz(id); // 404, jeżeli wizyta nie istnieje
        wizytaService.sprawdzReguly(wizytaForm, bledy);
        if (bledy.hasErrors()) {
            model.addAttribute("id", id);
            return FORMULARZ;
        }
        wizytaService.zapisz(id, wizytaForm);
        przekierowanie.addFlashAttribute("komunikat", "Zapisano zmiany w wizycie.");
        return "redirect:/wizyty/" + id;
    }

    @PostMapping("/{id}/usun")
    public String usun(@PathVariable Long id, RedirectAttributes przekierowanie) {
        wizytaService.usun(id);
        przekierowanie.addFlashAttribute("komunikat", "Wizyta została usunięta.");
        return "redirect:/wizyty";
    }

    private Wizyta pobierz(Long id) {
        return wizytaService.znajdz(id).orElseThrow(() -> new BrakDanychException("wizyty", id));
    }
}
