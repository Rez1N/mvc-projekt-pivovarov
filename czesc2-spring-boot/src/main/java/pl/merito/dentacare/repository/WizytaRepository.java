package pl.merito.dentacare.repository;

import org.springframework.stereotype.Repository;
import pl.merito.dentacare.model.StatusWizyty;
import pl.merito.dentacare.model.Wizyta;

import java.util.Comparator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

/** Repozytorium wizyt w pamięci – bean Springa (jedna instancja w aplikacji). */
@Repository
public class WizytaRepository {

    /** Kolejność na listach: najpierw data, potem godzina. */
    private static final Comparator<Wizyta> WG_TERMINU =
            Comparator.comparing(Wizyta::getData).thenComparing(Wizyta::getGodzina);

    private final Map<Long, Wizyta> dane = new ConcurrentHashMap<>();
    private final AtomicLong sekwencja = new AtomicLong();

    public Wizyta zapisz(Wizyta wizyta) {
        if (wizyta.getId() == null) {
            wizyta.setId(sekwencja.incrementAndGet());
        }
        dane.put(wizyta.getId(), wizyta);
        return wizyta;
    }

    public Optional<Wizyta> znajdz(Long id) {
        return Optional.ofNullable(id == null ? null : dane.get(id));
    }

    public boolean usun(Long id) {
        return id != null && dane.remove(id) != null;
    }

    public List<Wizyta> wszystkie() {
        return dane.values().stream().sorted(WG_TERMINU).toList();
    }

    /** Wizyty jednego dentysty – strona "wiele" relacji 1:N. */
    public List<Wizyta> dlaDentysty(Long dentystaId) {
        return dane.values().stream()
                .filter(w -> w.getDentysta() != null && w.getDentysta().getId().equals(dentystaId))
                .sorted(WG_TERMINU)
                .toList();
    }

    /**
     * Wyszukiwanie z filtrami. Pusty filtr (null lub pusty tekst) jest pomijany.
     *
     * @param fraza      fragment imienia lub nazwiska pacjenta albo nazwy zabiegu
     * @param dentystaId tylko wizyty wskazanego dentysty
     * @param status     tylko wizyty o wskazanym statusie
     */
    public List<Wizyta> szukaj(String fraza, Long dentystaId, StatusWizyty status) {
        String f = fraza == null ? "" : fraza.trim().toLowerCase(Locale.ROOT);
        return dane.values().stream()
                .filter(w -> f.isEmpty()
                        || w.getPacjent().toLowerCase(Locale.ROOT).contains(f)
                        || w.getZabieg().toLowerCase(Locale.ROOT).contains(f))
                .filter(w -> dentystaId == null || w.getDentysta().getId().equals(dentystaId))
                .filter(w -> status == null || w.getStatus() == status)
                .sorted(WG_TERMINU)
                .toList();
    }
}
