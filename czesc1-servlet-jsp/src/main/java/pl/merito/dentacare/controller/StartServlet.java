package pl.merito.dentacare.controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/**
 * Servlet startowy aplikacji DentaCare.
 * GET  /start – strona z formularzem (widok start.jsp),
 * POST /start – powitanie z imieniem z formularza (widok powitanie.jsp).
 * Servlet nie generuje HTML – przekazuje dane do widoków JSP.
 */
@WebServlet("/start")
public class StartServlet extends HttpServlet {

    private static final DateTimeFormatter FORMAT = DateTimeFormatter.ofPattern("dd.MM.yyyy HH:mm");

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        req.setAttribute("czas", LocalDateTime.now().format(FORMAT));
        req.getRequestDispatcher("/WEB-INF/views/start.jsp").forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        req.setCharacterEncoding("UTF-8");
        req.getRequestDispatcher("/WEB-INF/views/powitanie.jsp").forward(req, resp);
    }
}
