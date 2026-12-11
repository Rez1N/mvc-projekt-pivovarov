package pl.merito.dentacare.controller;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.Map;

/** Strona potwierdzenia – cel przekierowania po poprawnej rejestracji. */
@WebServlet("/potwierdzenie")
public class PotwierdzenieServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        HttpSession sesja = req.getSession(false);
        @SuppressWarnings("unchecked")
        Map<String, String> r = sesja == null ? null : (Map<String, String>) sesja.getAttribute("rejestracja");
        if (r == null) {
            // brak danych (np. wejście bezpośrednio na adres) – wracamy do formularza
            resp.sendRedirect(req.getContextPath() + "/rejestracja");
            return;
        }

        resp.setContentType("text/html;charset=UTF-8");
        PrintWriter out = resp.getWriter();
        out.println("<!DOCTYPE html><html lang='pl'><head><meta charset='UTF-8'><title>Potwierdzenie – DentaCare</title></head><body>");
        out.println("<h1>Wizyta zarejestrowana</h1>");
        out.println("<p>Pacjent: " + escape(r.get("imie")) + " " + escape(r.get("nazwisko")) + "</p>");
        out.println("<p>Telefon: " + escape(r.get("telefon")) + "</p>");
        out.println("<p>Data wizyty: " + escape(r.get("data")) + "</p>");
        out.println("<p><a href='" + req.getContextPath() + "/rejestracja'>Zarejestruj kolejną wizytę</a></p>");
        out.println("</body></html>");
    }

    private static String escape(String s) {
        return s.replace("&", "&amp;").replace("<", "&lt;").replace(">", "&gt;");
    }
}
