package pl.merito.dentacare.model;

/**
 * Lekarz dentysta pracujący w przychodni.
 * Jeden dentysta może mieć wiele wizyt (relacja 1:N z klasą Wizyta).
 */
public class Dentysta {

    private Long id;
    private String imie;
    private String nazwisko;
    private String specjalizacja;
    private int gabinet;

    public Dentysta() {
    }

    public Dentysta(Long id, String imie, String nazwisko, String specjalizacja, int gabinet) {
        this.id = id;
        this.imie = imie;
        this.nazwisko = nazwisko;
        this.specjalizacja = specjalizacja;
        this.gabinet = gabinet;
    }

    /** Imię i nazwisko z tytułem – wygodne do wyświetlania w widokach. */
    public String getPelneImie() {
        return "lek. dent. " + imie + " " + nazwisko;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getImie() {
        return imie;
    }

    public void setImie(String imie) {
        this.imie = imie;
    }

    public String getNazwisko() {
        return nazwisko;
    }

    public void setNazwisko(String nazwisko) {
        this.nazwisko = nazwisko;
    }

    public String getSpecjalizacja() {
        return specjalizacja;
    }

    public void setSpecjalizacja(String specjalizacja) {
        this.specjalizacja = specjalizacja;
    }

    public int getGabinet() {
        return gabinet;
    }

    public void setGabinet(int gabinet) {
        this.gabinet = gabinet;
    }

    /** Inicjały do awatara na liście dentystów, np. "AN". */
    public String getInicjaly() {
        return (imie.isEmpty() ? "" : imie.substring(0, 1)) + (nazwisko.isEmpty() ? "" : nazwisko.substring(0, 1));
    }
}
