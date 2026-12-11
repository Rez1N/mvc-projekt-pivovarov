package pl.merito.dentacare.model;

/** Etap, na którym znajduje się wizyta. */
public enum StatusWizyty {

    ZAPLANOWANA("Zaplanowana"),
    ZAKONCZONA("Zakończona"),
    ODWOLANA("Odwołana");

    private final String etykieta;

    StatusWizyty(String etykieta) {
        this.etykieta = etykieta;
    }

    public String getEtykieta() {
        return etykieta;
    }
}
