package pl.merito.dentacare.service;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.validation.BeanPropertyBindingResult;
import org.springframework.validation.Errors;
import pl.merito.dentacare.model.Dentysta;
import pl.merito.dentacare.model.StatusWizyty;
import pl.merito.dentacare.model.Wizyta;
import pl.merito.dentacare.model.WizytaForm;
import pl.merito.dentacare.repository.DentystaRepository;
import pl.merito.dentacare.repository.WizytaRepository;
import pl.merito.dentacare.service.WizytaService.Sortowanie;

import java.time.Clock;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.ZoneId;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

/** Testy jednostkowe serwisu – bez uruchamiania Springa, ze stałym "dzisiaj" = 2026-12-10. */
class WizytaServiceTest {

    private static final LocalDate DZIS = LocalDate.of(2026, 12, 10);

    private WizytaRepository wizyty;
    private WizytaService serwis;
    private Dentysta dentysta;

    @BeforeEach
    void przygotuj() {
        wizyty = new WizytaRepository();
        DentystaRepository dentysci = new DentystaRepository();
        dentysta = dentysci.zapisz(new Dentysta(null, "Anna", "Nowak", "Stomatologia zachowawcza", 101));
        Clock zegar = Clock.fixed(DZIS.atStartOfDay(ZoneId.systemDefault()).toInstant(), ZoneId.systemDefault());
        serwis = new WizytaService(wizyty, dentysci, zegar);
    }

    private WizytaForm poprawnyFormularz() {
        WizytaForm f = new WizytaForm();
        f.setPacjentImie("Jan");
        f.setPacjentNazwisko("Kowalski");
        f.setTelefon("600100200");
        f.setData(DZIS.plusDays(1));
        f.setGodzina(LocalTime.of(10, 0));
        f.setZabieg("Przegląd");
        f.setStatus(StatusWizyty.ZAPLANOWANA);
        f.setDentystaId(dentysta.getId());
        return f;
    }

    private Errors sprawdz(WizytaForm f) {
        Errors bledy = new BeanPropertyBindingResult(f, "wizytaForm");
        serwis.sprawdzReguly(f, bledy);
        return bledy;
    }

    @Test
    void poprawnyFormularzNieMaBledow() {
        assertThat(sprawdz(poprawnyFormularz()).hasErrors()).isFalse();
    }

    @Test
    void godzinaPozaGodzinamiPracyJestBledem() {
        WizytaForm f = poprawnyFormularz();
        f.setGodzina(LocalTime.of(20, 0));
        assertThat(sprawdz(f).getFieldError("godzina")).isNotNull();
    }

    @Test
    void zaplanowanaWizytaZPrzeszlosciJestBledem_aleZakonczonaNie() {
        WizytaForm f = poprawnyFormularz();
        f.setData(DZIS.minusDays(1));
        assertThat(sprawdz(f).getFieldError("data")).isNotNull();

        f.setStatus(StatusWizyty.ZAKONCZONA);
        assertThat(sprawdz(f).hasErrors()).isFalse();
    }

    @Test
    void zapisDodajeIEdytujeWizyte() {
        Wizyta nowa = serwis.zapisz(null, poprawnyFormularz());
        assertThat(nowa.getId()).isNotNull();
        assertThat(nowa.getDentysta()).isSameAs(dentysta);

        WizytaForm zmiana = poprawnyFormularz();
        zmiana.setZabieg("Leczenie kanałowe");
        serwis.zapisz(nowa.getId(), zmiana);
        assertThat(wizyty.znajdz(nowa.getId())).get().extracting(Wizyta::getZabieg).isEqualTo("Leczenie kanałowe");
    }

    @Test
    void usuniecieNieistniejacejWizytyZglaszaBrakDanych() {
        assertThatThrownBy(() -> serwis.usun(999L)).isInstanceOf(BrakDanychException.class);
    }

    @Test
    void wyszukiwanieSortujeIDzieliNaStrony() {
        for (String nazwisko : new String[]{"Zieliński", "Adamski", "Majewski", "Bąk", "Kowalski", "Nowicki", "Lis"}) {
            WizytaForm f = poprawnyFormularz();
            f.setPacjentNazwisko(nazwisko);
            serwis.zapisz(null, f);
        }
        Strona<Wizyta> pierwsza = serwis.szukaj(null, null, null, Sortowanie.PACJENT, 1);
        assertThat(pierwsza.wszystkich()).isEqualTo(7);
        assertThat(pierwsza.liczbaStron()).isEqualTo(2);
        assertThat(pierwsza.elementy()).hasSize(WizytaService.ROZMIAR_STRONY);
        assertThat(pierwsza.elementy().get(0).getPacjentNazwisko()).isEqualTo("Adamski");

        Strona<Wizyta> druga = serwis.szukaj(null, null, null, Sortowanie.PACJENT, 2);
        assertThat(druga.elementy()).extracting(Wizyta::getPacjentNazwisko).containsExactly("Nowicki", "Zieliński");

        assertThat(serwis.szukaj("kowal", null, null, Sortowanie.TERMIN, 1).wszystkich()).isEqualTo(1);
    }
}
