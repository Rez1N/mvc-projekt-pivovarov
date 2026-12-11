package pl.merito.dentacare.model;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDate;
import java.time.LocalTime;

/**
 * Obiekt formularza wizyty (wiązany przez @ModelAttribute) z regułami Bean Validation.
 * Zamiast encji Wizyta formularz przechowuje tylko id dentysty – encję dobiera serwis.
 */
public class WizytaForm {

    @NotBlank(message = "Imię jest wymagane.")
    @Size(min = 2, max = 50, message = "Imię musi mieć od 2 do 50 znaków.")
    private String pacjentImie;

    @NotBlank(message = "Nazwisko jest wymagane.")
    @Size(min = 2, max = 50, message = "Nazwisko musi mieć od 2 do 50 znaków.")
    private String pacjentNazwisko;

    @NotBlank(message = "Telefon jest wymagany.")
    @Pattern(regexp = "\\d{9}", message = "Telefon musi składać się z 9 cyfr.")
    private String telefon;

    @NotNull(message = "Podaj datę wizyty.")
    @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
    private LocalDate data;

    @NotNull(message = "Podaj godzinę wizyty.")
    @DateTimeFormat(iso = DateTimeFormat.ISO.TIME)
    private LocalTime godzina;

    @NotBlank(message = "Opis zabiegu jest wymagany.")
    @Size(min = 3, max = 100, message = "Opis zabiegu musi mieć od 3 do 100 znaków.")
    private String zabieg;

    @NotNull(message = "Wybierz status wizyty.")
    private StatusWizyty status = StatusWizyty.ZAPLANOWANA;

    @NotNull(message = "Wybierz dentystę.")
    private Long dentystaId;

    /** Formularz wypełniony danymi istniejącej wizyty (edycja). */
    public static WizytaForm z(Wizyta w) {
        WizytaForm f = new WizytaForm();
        f.pacjentImie = w.getPacjentImie();
        f.pacjentNazwisko = w.getPacjentNazwisko();
        f.telefon = w.getTelefon();
        f.data = w.getData();
        f.godzina = w.getGodzina();
        f.zabieg = w.getZabieg();
        f.status = w.getStatus();
        f.dentystaId = w.getDentysta().getId();
        return f;
    }

    public String getPacjentImie() { return pacjentImie; }
    public void setPacjentImie(String pacjentImie) { this.pacjentImie = pacjentImie; }

    public String getPacjentNazwisko() { return pacjentNazwisko; }
    public void setPacjentNazwisko(String pacjentNazwisko) { this.pacjentNazwisko = pacjentNazwisko; }

    public String getTelefon() { return telefon; }
    public void setTelefon(String telefon) { this.telefon = telefon; }

    public LocalDate getData() { return data; }
    public void setData(LocalDate data) { this.data = data; }

    public LocalTime getGodzina() { return godzina; }
    public void setGodzina(LocalTime godzina) { this.godzina = godzina; }

    public String getZabieg() { return zabieg; }
    public void setZabieg(String zabieg) { this.zabieg = zabieg; }

    public StatusWizyty getStatus() { return status; }
    public void setStatus(StatusWizyty status) { this.status = status; }

    public Long getDentystaId() { return dentystaId; }
    public void setDentystaId(Long dentystaId) { this.dentystaId = dentystaId; }
}
