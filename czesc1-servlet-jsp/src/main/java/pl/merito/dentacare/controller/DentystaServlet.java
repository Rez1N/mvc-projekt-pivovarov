package pl.merito.dentacare.controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import pl.merito.dentacare.config.AplikacjaListener;
import pl.merito.dentacare.model.Dentysta;
import pl.merito.dentacare.repository.DentystaRepository;
import pl.merito.dentacare.repository.WizytaRepository;

import java.io.IOException;
import java.util.Optional;

/**
 * Kontroler dentystów.
 * GET /dentysci       – lista dentystów,
 * GET /dentysci?id=N  – szczegóły dentysty wraz z listą jego wizyt (relacja 1:N).
 */
@WebServlet("/dentysci")
public class DentystaServlet extends HttpServlet {

    private DentystaRepository dentysci;
    private WizytaRepository wizyty;

    @Override
    public void init() {
        dentysci = (DentystaRepository) getServletContext().getAttribute(AplikacjaListener.DENTYSCI);
        wizyty = (WizytaRepository) getServletContext().getAttribute(AplikacjaListener.WIZYTY);
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String id = req.getParameter("id");
        if (id == null) {
            req.setAttribute("dentysci", dentysci.wszyscy());
            req.getRequestDispatcher("/WEB-INF/views/dentysci/lista.jsp").forward(req, resp);
            return;
        }

        Optional<Dentysta> dentysta = dentysci.znajdz(Parametry.naLong(id));
        if (dentysta.isEmpty()) {
            resp.sendError(HttpServletResponse.SC_NOT_FOUND, "Nie znaleziono dentysty o id " + id);
            return;
        }
        req.setAttribute("dentysta", dentysta.get());
        req.setAttribute("wizyty", wizyty.dlaDentysty(dentysta.get().getId()));
        req.getRequestDispatcher("/WEB-INF/views/dentysci/szczegoly.jsp").forward(req, resp);
    }
}
