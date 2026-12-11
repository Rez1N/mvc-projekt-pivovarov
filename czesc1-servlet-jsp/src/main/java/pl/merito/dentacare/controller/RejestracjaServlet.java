package pl.merito.dentacare.controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;

/**
 * Rejestracja pacjenta na wizytę.
 * GET  /rejestracja – przekazuje (forward) żądanie do widoku formularza,
 * POST /rejestracja – waliduje dane; przy błędach forward z komunikatami,
 *                     przy sukcesie zapis w sesji i przekierowanie (redirect) na potwierdzenie.
 */
@WebServlet("/rejestracja")
public class RejestracjaServlet extends HttpServlet {

    private static final String WIDOK = "/WEB-INF/views/rejestracja.jsp";

    private final AtomicInteger licznikZadan = new AtomicInteger();

    @Override
    public void init() throws ServletException {
        // wywoływane raz – przy pierwszym użyciu servletu (lub przy starcie aplikacji)
        log("RejestracjaServlet: init() – servlet utworzony");
    }

    @Override
    public void destroy() {
        // wywoływane raz – przy zatrzymaniu aplikacji lub serwera
        log("RejestracjaServlet: destroy() – obsłużono żądań: " + licznikZadan.get());
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        licznikZadan.incrementAndGet();
        req.getRequestDispatcher(WIDOK).forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        licznikZadan.incrementAndGet();
        req.setCharacterEncoding("UTF-8");

        String imie = trim(req.getParameter("imie"));
        String nazwisko = trim(req.getParameter("nazwisko"));
        String telefon = trim(req.getParameter("telefon"));
        String data = trim(req.getParameter("data"));

        Map<String, String> bledy = new LinkedHashMap<>();
        if (imie.length() < 2 || imie.length() > 50) {
            bledy.put("imie", "Imię jest wymagane (2–50 znaków).");
        }
        if (nazwisko.length() < 2 || nazwisko.length() > 50) {
            bledy.put("nazwisko", "Nazwisko jest wymagane (2–50 znaków).");
        }
        if (!telefon.matches("\\d{9}")) {
            bledy.put("telefon", "Telefon musi składać się z 9 cyfr.");
        }
        try {
            if (LocalDate.parse(data).isBefore(LocalDate.now())) {
                bledy.put("data", "Data wizyty nie może być z przeszłości.");
            }
        } catch (DateTimeParseException e) {
            bledy.put("data", "Podaj poprawną datę wizyty.");
        }

        if (!bledy.isEmpty()) {
            // forward: ten sam request (z wpisanymi danymi i błędami) trafia do formularza
            req.setAttribute("bledy", bledy);
            req.getRequestDispatcher(WIDOK).forward(req, resp);
            return;
        }

        // sukces: dane do sesji, a przeglądarka dostaje redirect (wzorzec Post/Redirect/Get)
        req.getSession().setAttribute("rejestracja",
                Map.of("imie", imie, "nazwisko", nazwisko, "telefon", telefon, "data", data));
        resp.sendRedirect(req.getContextPath() + "/potwierdzenie");
    }

    private static String trim(String s) {
        return s == null ? "" : s.trim();
    }
}
