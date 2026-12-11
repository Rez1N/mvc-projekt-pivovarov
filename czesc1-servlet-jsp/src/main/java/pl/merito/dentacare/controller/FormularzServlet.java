package pl.merito.dentacare.controller;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.Map;

/**
 * Wyświetla formularz rejestracji. Wywoływany przez forward z RejestracjaServlet,
 * dlatego obsługuje GET i POST w ten sam sposób.
 */
@WebServlet("/rejestracja-formularz")
public class FormularzServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        @SuppressWarnings("unchecked")
        Map<String, String> bledy = (Map<String, String>) req.getAttribute("bledy");
        if (bledy == null) {
            bledy = Map.of();
        }

        resp.setContentType("text/html;charset=UTF-8");
        PrintWriter out = resp.getWriter();
        out.println("<!DOCTYPE html><html lang='pl'><head><meta charset='UTF-8'><title>Rejestracja – DentaCare</title></head><body>");
        out.println("<h1>Rejestracja na wizytę</h1>");
        out.println("<form method='post' action='" + req.getContextPath() + "/rejestracja'>");
        pole(out, "Imię", "imie", "text", req.getParameter("imie"), bledy.get("imie"));
        pole(out, "Nazwisko", "nazwisko", "text", req.getParameter("nazwisko"), bledy.get("nazwisko"));
        pole(out, "Telefon", "telefon", "text", req.getParameter("telefon"), bledy.get("telefon"));
        pole(out, "Data wizyty", "data", "date", req.getParameter("data"), bledy.get("data"));
        out.println("<button type='submit'>Zarejestruj</button>");
        out.println("</form>");
        out.println("<p><a href='" + req.getContextPath() + "/'>Strona główna</a></p>");
        out.println("</body></html>");
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        doGet(req, resp);
    }

    private static void pole(PrintWriter out, String etykieta, String nazwa, String typ, String wartosc, String blad) {
        out.println("<p><label>" + etykieta + ": <input type='" + typ + "' name='" + nazwa + "' value='"
                + escape(wartosc) + "'></label>");
        if (blad != null) {
            out.println(" <span style='color:#b00020'>" + blad + "</span>");
        }
        out.println("</p>");
    }

    private static String escape(String s) {
        if (s == null) {
            return "";
        }
        return s.replace("&", "&amp;").replace("<", "&lt;").replace(">", "&gt;").replace("'", "&#39;").replace("\"", "&quot;");
    }
}
