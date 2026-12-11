package pl.merito.dentacare.service;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

/** Zgłaszany, gdy żądany obiekt nie istnieje – obsługiwany globalnie jako błąd 404. */
@ResponseStatus(HttpStatus.NOT_FOUND)
public class BrakDanychException extends RuntimeException {

    public BrakDanychException(String czego, Long id) {
        super("Nie znaleziono " + czego + " o id " + id);
    }
}
