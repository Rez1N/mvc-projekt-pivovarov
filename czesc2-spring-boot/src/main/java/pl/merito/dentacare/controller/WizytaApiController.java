package pl.merito.dentacare.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import pl.merito.dentacare.model.Wizyta;
import pl.merito.dentacare.service.WizytaService;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

/**
 * Kontroler REST: zwraca dane w formacie JSON zamiast nazwy widoku.
 * GET /api/wizyty – lista wizyt (opcjonalnie filtrowana parametrem q).
 */
@RestController
@RequestMapping("/api/wizyty")
public class WizytaApiController {

    private final WizytaService wizytaService;

    public WizytaApiController(WizytaService wizytaService) {
        this.wizytaService = wizytaService;
    }

    @GetMapping
    public List<WizytaDto> lista(@RequestParam(required = false) String q) {
        return wizytaService.wszystkie(q).stream().map(WizytaDto::z).toList();
    }

    /** Uproszczony widok wizyty dla API – bez danych technicznych modelu. */
    public record WizytaDto(Long id, String pacjent, LocalDate data, LocalTime godzina,
                            String zabieg, String status, String dentysta) {
        static WizytaDto z(Wizyta w) {
            return new WizytaDto(w.getId(), w.getPacjentImie() + " " + w.getPacjentNazwisko(), w.getData(),
                    w.getGodzina(), w.getZabieg(), w.getStatus().getEtykieta(), w.getDentysta().getPelneImie());
        }
    }
}
