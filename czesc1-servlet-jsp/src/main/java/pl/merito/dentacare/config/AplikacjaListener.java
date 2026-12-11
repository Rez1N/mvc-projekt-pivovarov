package pl.merito.dentacare.config;

import jakarta.servlet.ServletContext;
import jakarta.servlet.ServletContextEvent;
import jakarta.servlet.ServletContextListener;
import jakarta.servlet.annotation.WebListener;
import pl.merito.dentacare.repository.DentystaRepository;
import pl.merito.dentacare.repository.WizytaRepository;

/**
 * Przy starcie aplikacji tworzy repozytoria (jedna instancja na całą aplikację)
 * i udostępnia je kontrolerom jako atrybuty kontekstu aplikacji.
 */
@WebListener
public class AplikacjaListener implements ServletContextListener {

    public static final String DENTYSCI = "dentystaRepository";
    public static final String WIZYTY = "wizytaRepository";

    @Override
    public void contextInitialized(ServletContextEvent sce) {
        DentystaRepository dentysci = new DentystaRepository();
        WizytaRepository wizyty = new WizytaRepository();
        DaneStartowe.wypelnij(dentysci, wizyty);

        ServletContext kontekst = sce.getServletContext();
        kontekst.setAttribute(DENTYSCI, dentysci);
        kontekst.setAttribute(WIZYTY, wizyty);
        kontekst.log("DentaCare: repozytoria utworzone, dane przykładowe wczytane");
    }
}
