package pl.merito.dentacare.controller;

import jakarta.servlet.http.HttpServletRequest;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.method.annotation.MethodArgumentTypeMismatchException;
import org.springframework.web.servlet.resource.NoResourceFoundException;
import pl.merito.dentacare.service.BrakDanychException;

/**
 * Wspólna obsługa wyjątków dla wszystkich kontrolerów.
 * Zamiast domyślnej strony błędu Springa użytkownik widzi stronę w układzie aplikacji.
 */
@ControllerAdvice
public class GlobalnaObslugaBledow {

    private static final Logger log = LoggerFactory.getLogger(GlobalnaObslugaBledow.class);

    /** Brak obiektu o podanym id, nieistniejący adres lub id, które nie jest liczbą (np. /wizyty/abc). */
    @ExceptionHandler({BrakDanychException.class, NoResourceFoundException.class,
            MethodArgumentTypeMismatchException.class})
    @ResponseStatus(HttpStatus.NOT_FOUND)
    public String nieZnaleziono(Exception e, HttpServletRequest zadanie, Model model) {
        log.info("404 dla {}: {}", zadanie.getRequestURI(), e.getMessage());
        model.addAttribute("opis", e instanceof BrakDanychException ? e.getMessage() : "Strona o tym adresie nie istnieje.");
        model.addAttribute("adres", zadanie.getRequestURI());
        return "bledy/404";
    }

    /** Każdy inny, nieprzewidziany błąd – szczegóły tylko w logu, użytkownik dostaje ogólny komunikat. */
    @ExceptionHandler(Exception.class)
    @ResponseStatus(HttpStatus.INTERNAL_SERVER_ERROR)
    public String bladSerwera(Exception e, HttpServletRequest zadanie) {
        log.error("Błąd podczas obsługi {}", zadanie.getRequestURI(), e);
        return "bledy/500";
    }
}
