package pl.merito.dentacare.controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import pl.merito.dentacare.config.AplikacjaListener;
import pl.merito.dentacare.model.Wizyta;
import pl.merito.dentacare.repository.WizytaRepository;

import java.io.IOException;
import java.util.Optional;

/**
 * Kontroler wizyt.
 * GET /wizyty        – lista wizyt (widok wizyty/lista.jsp),
 * GET /wizyty?id=N   – szczegóły wizyty (widok wizyty/szczegoly.jsp).
 * Kontroler pobiera dane z modelu i przekazuje je do widoku jako atrybuty żądania.
 */
@WebServlet("/wizyty")
public class WizytaServlet extends HttpServlet {

    private WizytaRepository wizyty;

    @Override
    public void init() {
        wizyty = (WizytaRepository) getServletContext().getAttribute(AplikacjaListener.WIZYTY);
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String id = req.getParameter("id");
        if (id == null) {
            req.setAttribute("wizyty", wizyty.wszystkie());
            req.getRequestDispatcher("/WEB-INF/views/wizyty/lista.jsp").forward(req, resp);
            return;
        }

        Optional<Wizyta> wizyta = wizyty.znajdz(Parametry.naLong(id));
        if (wizyta.isEmpty()) {
            resp.sendError(HttpServletResponse.SC_NOT_FOUND, "Nie znaleziono wizyty o id " + id);
            return;
        }
        req.setAttribute("wizyta", wizyta.get());
        req.getRequestDispatcher("/WEB-INF/views/wizyty/szczegoly.jsp").forward(req, resp);
    }
}
