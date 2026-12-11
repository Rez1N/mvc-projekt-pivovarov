package pl.merito.dentacare.service;

import pl.merito.dentacare.model.Dentysta;
import pl.merito.dentacare.model.StatusWizyty;
import pl.merito.dentacare.model.Wizyta;
import pl.merito.dentacare.repository.DentystaRepository;

import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeParseException;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Optional;

/**
 * Dane formularza wizyty w postaci tekstowej (tak jak przychodzą z przeglądarki)
 * wraz z walidacją i zamianą na obiekt modelu.
 * Klasa nie zależy od Servlet API – kontroler tylko przepisuje do niej parametry żądania.
 */
public class WizytaFormularz {

    public static final LocalTime OTWARCIE = LocalTime.of(8, 0);
    public static final LocalTime ZAMKNIECIE = LocalTime.of(19, 30);

    private final Map<String, String> pola = new LinkedHashMap<>();
    private final Map<String, String> bledy = new LinkedHashMap<>();

    /** Formularz wypełniony danymi istniejącej wizyty (edycja). */
    public static WizytaFormularz z(Wizyta w) {
        WizytaFormularz f = new WizytaFormularz();
        f.ustaw("pacjentImie", w.getPacjentImie());
        f.ustaw("pacjentNazwisko", w.getPacjentNazwisko());
        f.ustaw("telefon", w.getTelefon());
        f.ustaw("data", w.getData().toString());
        f.ustaw("godzina", w.getGodzina().toString());
        f.ustaw("zabieg", w.getZabieg());
        f.ustaw("status", w.getStatus().name());
        f.ustaw("dentystaId", String.valueOf(w.getDentysta().getId()));
        return f;
    }

    public void ustaw(String pole, String wartosc) {
        pola.put(pole, wartosc == null ? "" : wartosc.trim());
    }

    public String get(String pole) {
        return pola.getOrDefault(pole, "");
    }

    /** Mapa wartości – używana przez widok (np. ${formularz.pola.telefon}). */
    public Map<String, String> getPola() {
        return pola;
    }

    public Map<String, String> getBledy() {
        return bledy;
    }

    /**
     * Sprawdza poprawność danych. Przy sukcesie przepisuje je do podanej wizyty i zwraca true.
     */
    public boolean przepiszDo(Wizyta wizyta, DentystaRepository dentysci) {
        bledy.clear();

        String imie = get("pacjentImie");
        String nazwisko = get("pacjentNazwisko");
        String telefon = get("telefon");
        String zabieg = get("zabieg");

        if (imie.length() < 2 || imie.length() > 50) {
            bledy.put("pacjentImie", "Imię jest wymagane (2–50 znaków).");
        }
        if (nazwisko.length() < 2 || nazwisko.length() > 50) {
            bledy.put("pacjentNazwisko", "Nazwisko jest wymagane (2–50 znaków).");
        }
        if (!telefon.matches("\\d{9}")) {
            bledy.put("telefon", "Telefon musi składać się z 9 cyfr.");
        }
        if (zabieg.length() < 3 || zabieg.length() > 100) {
            bledy.put("zabieg", "Opis zabiegu jest wymagany (3–100 znaków).");
        }

        StatusWizyty status = null;
        try {
            status = StatusWizyty.valueOf(get("status"));
        } catch (IllegalArgumentException e) {
            bledy.put("status", "Wybierz status wizyty.");
        }

        LocalDate data = null;
        try {
            data = LocalDate.parse(get("data"));
            if (status == StatusWizyty.ZAPLANOWANA && data.isBefore(LocalDate.now())) {
                bledy.put("data", "Zaplanowana wizyta nie może mieć daty z przeszłości.");
            }
        } catch (DateTimeParseException e) {
            bledy.put("data", "Podaj poprawną datę.");
        }

        LocalTime godzina = null;
        try {
            godzina = LocalTime.parse(get("godzina"));
            if (godzina.isBefore(OTWARCIE) || godzina.isAfter(ZAMKNIECIE)) {
                bledy.put("godzina", "Przychodnia przyjmuje w godzinach 08:00–19:30.");
            }
        } catch (DateTimeParseException e) {
            bledy.put("godzina", "Podaj poprawną godzinę.");
        }

        Optional<Dentysta> dentysta = Optional.empty();
        try {
            dentysta = dentysci.znajdz(Long.valueOf(get("dentystaId")));
        } catch (NumberFormatException e) {
            // obsłużone poniżej
        }
        if (dentysta.isEmpty()) {
            bledy.put("dentystaId", "Wybierz dentystę.");
        }

        if (!bledy.isEmpty()) {
            return false;
        }

        wizyta.setPacjentImie(imie);
        wizyta.setPacjentNazwisko(nazwisko);
        wizyta.setTelefon(telefon);
        wizyta.setData(data);
        wizyta.setGodzina(godzina);
        wizyta.setZabieg(zabieg);
        wizyta.setStatus(status);
        wizyta.setDentysta(dentysta.get());
        return true;
    }
}
