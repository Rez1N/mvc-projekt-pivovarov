package pl.merito.dentacare.controller;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.io.PrintWriter;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/**
 * Servlet startowy aplikacji DentaCare.
 * GET  /start – wyświetla stronę powitalną z prostym formularzem,
 * POST /start – odbiera imię z formularza i wyświetla powitanie.
 */
@WebServlet("/start")
public class StartServlet extends HttpServlet {

    private static final DateTimeFormatter FORMAT = DateTimeFormatter.ofPattern("dd.MM.yyyy HH:mm");

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        resp.setContentType("text/html;charset=UTF-8");
        PrintWriter out = resp.getWriter();
        out.println("<!DOCTYPE html><html lang='pl'><head><meta charset='UTF-8'><title>DentaCare</title></head><body>");
        out.println("<h1>DentaCare – przychodnia stomatologiczna</h1>");
        out.println("<p>Servlet działa. Obsłużono żądanie GET o " + LocalDateTime.now().format(FORMAT) + ".</p>");
        out.println("<form method='post' action='start'>");
        out.println("<label>Twoje imię: <input type='text' name='imie'></label> ");
        out.println("<button type='submit'>Wyślij (POST)</button>");
        out.println("</form>");
        out.println("</body></html>");
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        req.setCharacterEncoding("UTF-8");
        String imie = req.getParameter("imie");
        if (imie == null || imie.isBlank()) {
            imie = "Gościu";
        }
        resp.setContentType("text/html;charset=UTF-8");
        PrintWriter out = resp.getWriter();
        out.println("<!DOCTYPE html><html lang='pl'><head><meta charset='UTF-8'><title>DentaCare</title></head><body>");
        out.println("<h1>Witaj, " + escape(imie) + "!</h1>");
        out.println("<p>Obsłużono żądanie POST.</p>");
        out.println("<p><a href='start'>Wróć (GET)</a></p>");
        out.println("</body></html>");
    }

    /** Zabezpieczenie przed wstrzyknięciem HTML w wyświetlanym tekście. */
    private static String escape(String s) {
        return s.replace("&", "&amp;").replace("<", "&lt;").replace(">", "&gt;").replace("\"", "&quot;");
    }
}
