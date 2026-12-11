package pl.merito.dentacare.service;

import org.springframework.stereotype.Service;
import org.springframework.validation.Errors;
import pl.merito.dentacare.model.Dentysta;
import pl.merito.dentacare.model.StatusWizyty;
import pl.merito.dentacare.model.Wizyta;
import pl.merito.dentacare.model.WizytaForm;
import pl.merito.dentacare.repository.DentystaRepository;
import pl.merito.dentacare.repository.WizytaRepository;

import java.time.Clock;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;

/** Logika dotycząca wizyt – kontrolery korzystają z serwisu, a nie bezpośrednio z repozytorium. */
@Service
public class WizytaService {

    public static final LocalTime OTWARCIE = LocalTime.of(8, 0);
    public static final LocalTime ZAMKNIECIE = LocalTime.of(19, 30);
    public static final int ROZMIAR_STRONY = 5;

    private final WizytaRepository wizyty;
    private final DentystaRepository dentysci;
    private final Clock zegar;

    // wstrzykiwanie zależności przez konstruktor
    public WizytaService(WizytaRepository wizyty, DentystaRepository dentysci, Clock zegar) {
        this.wizyty = wizyty;
        this.dentysci = dentysci;
        this.zegar = zegar;
    }

    /** Wyszukiwanie + sortowanie + stronicowanie listy wizyt. */
    public Strona<Wizyta> szukaj(String fraza, Long dentystaId, StatusWizyty status, Sortowanie sort, int strona) {
        List<Wizyta> wynik = wizyty.szukaj(fraza, dentystaId, status).stream()
                .sorted(sort.komparator())
                .toList();
        return Strona.z(wynik, strona, ROZMIAR_STRONY);
    }

    /** Wszystkie wizyty pasujące do frazy (bez stronicowania), posortowane według terminu – dla API. */
    public List<Wizyta> wszystkie(String fraza) {
        return wizyty.szukaj(fraza, null, null).stream()
                .sorted(Sortowanie.TERMIN.komparator())
                .toList();
    }

    public Optional<Wizyta> znajdz(Long id) {
        return wizyty.znajdz(id);
    }

    /**
     * Reguły biznesowe, których nie da się wyrazić adnotacją na pojedynczym polu.
     * Błędy trafiają do tego samego obiektu Errors co błędy Bean Validation.
     */
    public void sprawdzReguly(WizytaForm form, Errors bledy) {
        if (form.getGodzina() != null
                && (form.getGodzina().isBefore(OTWARCIE) || form.getGodzina().isAfter(ZAMKNIECIE))) {
            bledy.rejectValue("godzina", "godzina.pozaGodzinami", "Przychodnia przyjmuje w godzinach 08:00–19:30.");
        }
        if (form.getData() != null && form.getStatus() == StatusWizyty.ZAPLANOWANA
                && form.getData().isBefore(LocalDate.now(zegar))) {
            bledy.rejectValue("data", "data.przeszla", "Zaplanowana wizyta nie może mieć daty z przeszłości.");
        }
        if (form.getDentystaId() != null && dentysci.znajdz(form.getDentystaId()).isEmpty()) {
            bledy.rejectValue("dentystaId", "dentysta.brak", "Wybrany dentysta nie istnieje.");
        }
    }

    /** Zapisuje nową wizytę (id == null) albo zmiany w istniejącej. */
    public Wizyta zapisz(Long id, WizytaForm form) {
        Wizyta wizyta = id == null
                ? new Wizyta()
                : wizyty.znajdz(id).orElseThrow(() -> new BrakDanychException("wizyty", id));
        Dentysta dentysta = dentysci.znajdz(form.getDentystaId())
                .orElseThrow(() -> new BrakDanychException("dentysty", form.getDentystaId()));
        wizyta.setPacjentImie(form.getPacjentImie().trim());
        wizyta.setPacjentNazwisko(form.getPacjentNazwisko().trim());
        wizyta.setTelefon(form.getTelefon().trim());
        wizyta.setData(form.getData());
        wizyta.setGodzina(form.getGodzina());
        wizyta.setZabieg(form.getZabieg().trim());
        wizyta.setStatus(form.getStatus());
        wizyta.setDentysta(dentysta);
        return wizyty.zapisz(wizyta);
    }

    public void usun(Long id) {
        if (!wizyty.usun(id)) {
            throw new BrakDanychException("wizyty", id);
        }
    }

    /** Dostępne sposoby sortowania listy wizyt. */
    public enum Sortowanie {
        TERMIN("termin", Comparator.comparing(Wizyta::getData).thenComparing(Wizyta::getGodzina)),
        PACJENT("pacjent", Comparator.comparing(Wizyta::getPacjentNazwisko).thenComparing(Wizyta::getPacjentImie)),
        DENTYSTA("dentysta", Comparator.comparing((Wizyta w) -> w.getDentysta().getNazwisko())
                .thenComparing(Wizyta::getData).thenComparing(Wizyta::getGodzina)),
        STATUS("status", Comparator.comparing(Wizyta::getStatus).thenComparing(Wizyta::getData));

        private final String etykieta;
        private final Comparator<Wizyta> komparator;

        Sortowanie(String etykieta, Comparator<Wizyta> komparator) {
            this.etykieta = etykieta;
            this.komparator = komparator;
        }

        public String getEtykieta() {
            return etykieta;
        }

        public Comparator<Wizyta> komparator() {
            return komparator;
        }
    }
}
