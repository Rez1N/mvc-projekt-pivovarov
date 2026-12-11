package pl.merito.dentacare.service;

import org.springframework.stereotype.Service;
import pl.merito.dentacare.model.Dentysta;
import pl.merito.dentacare.model.Wizyta;
import pl.merito.dentacare.repository.DentystaRepository;
import pl.merito.dentacare.repository.WizytaRepository;

import java.util.List;
import java.util.Optional;

/** Logika dotycząca dentystów. */
@Service
public class DentystaService {

    private final DentystaRepository dentysci;
    private final WizytaRepository wizyty;

    // wstrzykiwanie zależności przez konstruktor – Spring sam przekaże beany repozytoriów
    public DentystaService(DentystaRepository dentysci, WizytaRepository wizyty) {
        this.dentysci = dentysci;
        this.wizyty = wizyty;
    }

    public List<Dentysta> wszyscy() {
        return dentysci.wszyscy();
    }

    public Optional<Dentysta> znajdz(Long id) {
        return dentysci.znajdz(id);
    }

    public List<Wizyta> wizytyDentysty(Long dentystaId) {
        return wizyty.dlaDentysty(dentystaId);
    }
}
