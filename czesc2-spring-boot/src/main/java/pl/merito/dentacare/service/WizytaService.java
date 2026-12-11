package pl.merito.dentacare.service;

import org.springframework.stereotype.Service;
import pl.merito.dentacare.model.StatusWizyty;
import pl.merito.dentacare.model.Wizyta;
import pl.merito.dentacare.repository.WizytaRepository;

import java.util.List;
import java.util.Optional;

/** Logika dotycząca wizyt – kontrolery korzystają z serwisu, a nie bezpośrednio z repozytorium. */
@Service
public class WizytaService {

    private final WizytaRepository wizyty;

    public WizytaService(WizytaRepository wizyty) {
        this.wizyty = wizyty;
    }

    public List<Wizyta> szukaj(String fraza, Long dentystaId, StatusWizyty status) {
        return wizyty.szukaj(fraza, dentystaId, status);
    }

    public Optional<Wizyta> znajdz(Long id) {
        return wizyty.znajdz(id);
    }
}
