package pl.merito.dentacare.service;


/** Zgłaszany, gdy żądany obiekt nie istnieje – obsługiwany w GlobalnaObslugaBledow jako błąd 404. */
public class BrakDanychException extends RuntimeException {

    public BrakDanychException(String czego, Long id) {
        super("Nie znaleziono " + czego + " o id " + id);
    }
}
