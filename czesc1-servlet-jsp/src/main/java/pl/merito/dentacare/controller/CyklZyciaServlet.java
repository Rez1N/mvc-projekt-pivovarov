package pl.merito.dentacare.controller;

import jakarta.servlet.ServletConfig;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebInitParam;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.concurrent.atomic.AtomicInteger;

/**
 * Servlet demonstrujący cykl życia: init() → service() (doGet) → destroy().
 * Kontener tworzy jedną instancję servletu przy starcie aplikacji (loadOnStartup = 1)
 * i używa jej dla wszystkich żądań – dlatego licznik żądań jest wspólny dla wszystkich użytkowników.
 * Każdy etap cyklu zapisywany jest w logu serwera (logs/localhost.&lt;data&gt;.log).
 */
@WebServlet(urlPatterns = "/cykl-zycia", loadOnStartup = 1,
        initParams = @WebInitParam(name = "opis", value = "Servlet demonstrujący cykl życia"))
public class CyklZyciaServlet extends HttpServlet {

    private static final DateTimeFormatter FORMAT = DateTimeFormatter.ofPattern("dd.MM.yyyy HH:mm:ss");

    private final AtomicInteger licznikZadan = new AtomicInteger();
    private String czasInicjalizacji;
    private String opis;

    @Override
    public void init(ServletConfig config) throws ServletException {
        super.init(config);
        czasInicjalizacji = LocalDateTime.now().format(FORMAT);
        opis = config.getInitParameter("opis");
        log("CyklZyciaServlet: init() – instancja utworzona o " + czasInicjalizacji);
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        int numer = licznikZadan.incrementAndGet();
        log("CyklZyciaServlet: service()/doGet() – żądanie nr " + numer);
        req.setAttribute("opis", opis);
        req.setAttribute("czasInicjalizacji", czasInicjalizacji);
        req.setAttribute("numerZadania", numer);
        req.setAttribute("instancja", Integer.toHexString(System.identityHashCode(this)));
        req.setAttribute("watek", Thread.currentThread().getName());
        req.getRequestDispatcher("/WEB-INF/views/cykl-zycia.jsp").forward(req, resp);
    }

    @Override
    public void destroy() {
        log("CyklZyciaServlet: destroy() – instancja usuwana, obsłużono żądań: " + licznikZadan.get());
        super.destroy();
    }
}
