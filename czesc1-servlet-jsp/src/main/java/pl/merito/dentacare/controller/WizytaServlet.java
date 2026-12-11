package pl.merito.dentacare.controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import pl.merito.dentacare.config.AplikacjaListener;
import pl.merito.dentacare.model.StatusWizyty;
import pl.merito.dentacare.model.Wizyta;
import pl.merito.dentacare.repository.DentystaRepository;
import pl.merito.dentacare.repository.WizytaRepository;
import pl.merito.dentacare.service.WizytaFormularz;

import java.io.IOException;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.atomic.AtomicInteger;

/**
 * Kontroler wizyt – pełny CRUD.
 * <pre>
 * GET  /wizyty                  lista z wyszukiwaniem (q, dentystaId, status)
 * GET  /wizyty/szczegoly?id=N   szczegóły wizyty
 * GET  /wizyty/nowa             pusty formularz
 * POST /wizyty/nowa             zapis nowej wizyty
 * GET  /wizyty/edytuj?id=N      formularz z danymi wizyty
 * POST /wizyty/edytuj?id=N      zapis zmian
 * POST /wizyty/usun             usunięcie wizyty (id w treści formularza)
 * </pre>
 * Po poprawnym POST stosowany jest wzorzec Post/Redirect/Get, przy błędach – forward do formularza.
 */
@WebServlet(urlPatterns = {"/wizyty", "/wizyty/*"})
public class WizytaServlet extends HttpServlet {

    private static final String WIDOKI = "/WEB-INF/views/wizyty/";

    private final AtomicInteger licznikZadan = new AtomicInteger();
    private WizytaRepository wizyty;
    private DentystaRepository dentysci;

    @Override
    public void init() {
        wizyty = (WizytaRepository) getServletContext().getAttribute(AplikacjaListener.WIZYTY);
        dentysci = (DentystaRepository) getServletContext().getAttribute(AplikacjaListener.DENTYSCI);
        log("WizytaServlet: init() – servlet utworzony");
    }

    @Override
    public void destroy() {
        log("WizytaServlet: destroy() – obsłużono żądań: " + licznikZadan.get());
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        licznikZadan.incrementAndGet();
        String akcja = akcja(req);
        switch (akcja) {
            case "" -> lista(req, resp);
            case "/szczegoly" -> szczegoly(req, resp);
            case "/nowa" -> formularz(req, resp, new WizytaFormularz(), null);
            case "/edytuj" -> {
                Optional<Wizyta> w = wizyty.znajdz(Parametry.naLong(req.getParameter("id")));
                if (w.isEmpty()) {
                    nieZnaleziono(resp);
                    return;
                }
                formularz(req, resp, WizytaFormularz.z(w.get()), w.get().getId());
            }
            default -> nieZnaleziono(resp);
        }
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        licznikZadan.incrementAndGet();
        req.setCharacterEncoding("UTF-8");
        String akcja = akcja(req);
        switch (akcja) {
            case "/nowa" -> zapisz(req, resp, new Wizyta());
            case "/edytuj" -> {
                Optional<Wizyta> w = wizyty.znajdz(Parametry.naLong(req.getParameter("id")));
                if (w.isEmpty()) {
                    nieZnaleziono(resp);
                    return;
                }
                zapisz(req, resp, w.get());
            }
            case "/usun" -> {
                boolean usunieto = wizyty.usun(Parametry.naLong(req.getParameter("id")));
                req.getSession().setAttribute("komunikat", usunieto ? "Wizyta została usunięta." : "Wizyta już nie istnieje.");
                resp.sendRedirect(req.getContextPath() + "/wizyty");
            }
            default -> nieZnaleziono(resp);
        }
    }

    private void lista(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String q = Parametry.przytnij(req.getParameter("q"));
        Long dentystaId = Parametry.naLong(req.getParameter("dentystaId"));
        StatusWizyty status = null;
        try {
            status = StatusWizyty.valueOf(Parametry.przytnij(req.getParameter("status")));
        } catch (IllegalArgumentException e) {
            // brak lub niepoprawny status – filtr nie jest stosowany
        }

        List<Wizyta> wynik = wizyty.szukaj(q, dentystaId, status);
        req.setAttribute("wizyty", wynik);
        req.setAttribute("dentysci", dentysci.wszyscy());
        req.setAttribute("statusy", StatusWizyty.values());
        req.getRequestDispatcher(WIDOKI + "lista.jsp").forward(req, resp);
    }

    private void szczegoly(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        Optional<Wizyta> w = wizyty.znajdz(Parametry.naLong(req.getParameter("id")));
        if (w.isEmpty()) {
            nieZnaleziono(resp);
            return;
        }
        req.setAttribute("wizyta", w.get());
        req.getRequestDispatcher(WIDOKI + "szczegoly.jsp").forward(req, resp);
    }

    private void formularz(HttpServletRequest req, HttpServletResponse resp, WizytaFormularz formularz, Long id)
            throws ServletException, IOException {
        req.setAttribute("formularz", formularz);
        req.setAttribute("id", id);
        req.setAttribute("dentysci", dentysci.wszyscy());
        req.setAttribute("statusy", StatusWizyty.values());
        req.getRequestDispatcher(WIDOKI + "formularz.jsp").forward(req, resp);
    }

    private void zapisz(HttpServletRequest req, HttpServletResponse resp, Wizyta wizyta) throws ServletException, IOException {
        WizytaFormularz formularz = new WizytaFormularz();
        for (String pole : List.of("pacjentImie", "pacjentNazwisko", "telefon", "data", "godzina", "zabieg", "status", "dentystaId")) {
            formularz.ustaw(pole, req.getParameter(pole));
        }

        if (!formularz.przepiszDo(wizyta, dentysci)) {
            // forward: formularz z wpisanymi danymi i komunikatami błędów
            formularz(req, resp, formularz, wizyta.getId());
            return;
        }

        boolean nowa = wizyta.getId() == null;
        wizyty.zapisz(wizyta);
        req.getSession().setAttribute("komunikat", nowa ? "Dodano nową wizytę." : "Zapisano zmiany w wizycie.");
        // redirect: odświeżenie strony nie wyśle formularza ponownie
        resp.sendRedirect(req.getContextPath() + "/wizyty/szczegoly?id=" + wizyta.getId());
    }

    private static String akcja(HttpServletRequest req) {
        return req.getPathInfo() == null ? "" : req.getPathInfo();
    }

    private static void nieZnaleziono(HttpServletResponse resp) throws IOException {
        resp.sendError(HttpServletResponse.SC_NOT_FOUND, "Nie znaleziono wizyty");
    }
}
