package pl.merito.dentacare.model;

import java.time.LocalDate;
import java.time.LocalTime;

/**
 * Wizyta pacjenta u dentysty – encja główna aplikacji.
 * Każda wizyta jest przypisana do jednego dentysty (strona N relacji 1:N).
 */
public class Wizyta {

    private Long id;
    private String pacjentImie;
    private String pacjentNazwisko;
    private String telefon;
    private LocalDate data;
    private LocalTime godzina;
    private String zabieg;
    private StatusWizyty status = StatusWizyty.ZAPLANOWANA;
    private Dentysta dentysta;

    public Wizyta() {
    }

    public Wizyta(Long id, String pacjentImie, String pacjentNazwisko, String telefon,
                  LocalDate data, LocalTime godzina, String zabieg, StatusWizyty status, Dentysta dentysta) {
        this.id = id;
        this.pacjentImie = pacjentImie;
        this.pacjentNazwisko = pacjentNazwisko;
        this.telefon = telefon;
        this.data = data;
        this.godzina = godzina;
        this.zabieg = zabieg;
        this.status = status;
        this.dentysta = dentysta;
    }

    public String getPacjent() {
        return pacjentImie + " " + pacjentNazwisko;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getPacjentImie() {
        return pacjentImie;
    }

    public void setPacjentImie(String pacjentImie) {
        this.pacjentImie = pacjentImie;
    }

    public String getPacjentNazwisko() {
        return pacjentNazwisko;
    }

    public void setPacjentNazwisko(String pacjentNazwisko) {
        this.pacjentNazwisko = pacjentNazwisko;
    }

    public String getTelefon() {
        return telefon;
    }

    public void setTelefon(String telefon) {
        this.telefon = telefon;
    }

    public LocalDate getData() {
        return data;
    }

    public void setData(LocalDate data) {
        this.data = data;
    }

    public LocalTime getGodzina() {
        return godzina;
    }

    public void setGodzina(LocalTime godzina) {
        this.godzina = godzina;
    }

    public String getZabieg() {
        return zabieg;
    }

    public void setZabieg(String zabieg) {
        this.zabieg = zabieg;
    }

    public StatusWizyty getStatus() {
        return status;
    }

    public void setStatus(StatusWizyty status) {
        this.status = status;
    }

    public Dentysta getDentysta() {
        return dentysta;
    }

    public void setDentysta(Dentysta dentysta) {
        this.dentysta = dentysta;
    }

    /** Data w formacie używanym w Polsce (dd.MM.yyyy) – do wyświetlania w widokach. */
    public String getDataTekst() {
        return data == null ? "" : data.format(java.time.format.DateTimeFormatter.ofPattern("dd.MM.yyyy"));
    }
}
