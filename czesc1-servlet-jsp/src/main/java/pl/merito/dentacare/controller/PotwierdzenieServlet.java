package pl.merito.dentacare.controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;

/** Strona potwierdzenia – cel przekierowania po poprawnej rejestracji. */
@WebServlet("/potwierdzenie")
public class PotwierdzenieServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        HttpSession sesja = req.getSession(false);
        if (sesja == null || sesja.getAttribute("rejestracja") == null) {
            // brak danych (np. wejście bezpośrednio na adres) – wracamy do formularza
            resp.sendRedirect(req.getContextPath() + "/rejestracja");
            return;
        }
        // dane odczyta widok z sessionScope
        req.getRequestDispatcher("/WEB-INF/views/potwierdzenie.jsp").forward(req, resp);
    }
}
