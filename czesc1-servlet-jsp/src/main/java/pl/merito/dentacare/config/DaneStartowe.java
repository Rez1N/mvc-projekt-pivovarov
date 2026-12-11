package pl.merito.dentacare.config;

import pl.merito.dentacare.model.Dentysta;
import pl.merito.dentacare.model.StatusWizyty;
import pl.merito.dentacare.model.Wizyta;
import pl.merito.dentacare.repository.DentystaRepository;
import pl.merito.dentacare.repository.WizytaRepository;

import java.time.LocalDate;
import java.time.LocalTime;

/** Przykładowe dane, aby aplikacja po uruchomieniu nie była pusta. */
public final class DaneStartowe {

    private DaneStartowe() {
    }

    public static void wypelnij(DentystaRepository dentysci, WizytaRepository wizyty) {
        Dentysta nowak = dentysci.zapisz(new Dentysta(null, "Anna", "Nowak", "Stomatologia zachowawcza", 101));
        Dentysta wisniewski = dentysci.zapisz(new Dentysta(null, "Piotr", "Wiśniewski", "Ortodoncja", 102));
        Dentysta zielinska = dentysci.zapisz(new Dentysta(null, "Katarzyna", "Zielińska", "Chirurgia stomatologiczna", 103));

        LocalDate dzis = LocalDate.now();
        wizyty.zapisz(new Wizyta(null, "Jan", "Kowalski", "600100200", dzis.plusDays(1), LocalTime.of(9, 0),
                "Przegląd kontrolny", StatusWizyty.ZAPLANOWANA, nowak));
        wizyty.zapisz(new Wizyta(null, "Maria", "Lewandowska", "601222333", dzis.plusDays(1), LocalTime.of(10, 30),
                "Leczenie próchnicy", StatusWizyty.ZAPLANOWANA, nowak));
        wizyty.zapisz(new Wizyta(null, "Tomasz", "Wójcik", "602444555", dzis.plusDays(2), LocalTime.of(12, 0),
                "Kontrola aparatu ortodontycznego", StatusWizyty.ZAPLANOWANA, wisniewski));
        wizyty.zapisz(new Wizyta(null, "Agnieszka", "Kamińska", "603666777", dzis.minusDays(3), LocalTime.of(14, 15),
                "Ekstrakcja zęba ósmego", StatusWizyty.ZAKONCZONA, zielinska));
        wizyty.zapisz(new Wizyta(null, "Paweł", "Dąbrowski", "604888999", dzis.minusDays(1), LocalTime.of(8, 30),
                "Skaling i piaskowanie", StatusWizyty.ODWOLANA, nowak));
    }
}
