package pl.merito.dentacare.controller;

import jakarta.servlet.ServletContext;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import pl.merito.dentacare.config.AplikacjaListener;
import pl.merito.dentacare.repository.DentystaRepository;
import pl.merito.dentacare.repository.WizytaRepository;

import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.LinkedHashMap;
import java.util.Map;

/**
 * Servlet informacyjny GET /info – dane o serwerze, żądaniu, sesji i aplikacji.
 * Liczba odwiedzin strony w bieżącej sesji przechowywana jest w atrybucie sesji.
 */
@WebServlet("/info")
public class InfoServlet extends HttpServlet {

    static final String LICZNIK_W_SESJI = "odwiedzinyInfo";
    private static final DateTimeFormatter FORMAT = DateTimeFormatter.ofPattern("dd.MM.yyyy HH:mm:ss");

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        ServletContext kontekst = getServletContext();
        HttpSession sesja = req.getSession();
        Integer odwiedziny = (Integer) sesja.getAttribute(LICZNIK_W_SESJI);
        odwiedziny = odwiedziny == null ? 1 : odwiedziny + 1;
        sesja.setAttribute(LICZNIK_W_SESJI, odwiedziny);

        DentystaRepository dentysci = (DentystaRepository) kontekst.getAttribute(AplikacjaListener.DENTYSCI);
        WizytaRepository wizyty = (WizytaRepository) kontekst.getAttribute(AplikacjaListener.WIZYTY);

        Map<String, String> serwer = new LinkedHashMap<>();
        serwer.put("Serwer", kontekst.getServerInfo());
        serwer.put("Servlet API", kontekst.getMajorVersion() + "." + kontekst.getMinorVersion());
        serwer.put("Java", System.getProperty("java.version"));
        serwer.put("Ścieżka kontekstu", req.getContextPath());

        Map<String, String> zadanie = new LinkedHashMap<>();
        zadanie.put("Metoda", req.getMethod());
        zadanie.put("Adres żądania", req.getRequestURI());
        zadanie.put("Adres klienta", req.getRemoteAddr());
        zadanie.put("Przeglądarka", String.valueOf(req.getHeader("User-Agent")));
        zadanie.put("Czas obsługi", LocalDateTime.now().format(FORMAT));

        Map<String, String> aplikacja = new LinkedHashMap<>();
        aplikacja.put("Liczba dentystów", String.valueOf(dentysci.wszyscy().size()));
        aplikacja.put("Liczba wizyt", String.valueOf(wizyty.wszystkie().size()));
        aplikacja.put("Nowa sesja", sesja.isNew() ? "tak" : "nie");

        req.setAttribute("serwer", serwer);
        req.setAttribute("zadanie", zadanie);
        req.setAttribute("aplikacja", aplikacja);
        req.getRequestDispatcher("/WEB-INF/views/info.jsp").forward(req, resp);
    }
}
