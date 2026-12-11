package pl.merito.dentacare.repository;

import pl.merito.dentacare.model.Dentysta;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

/** Repozytorium dentystów przechowujące dane w pamięci. */
public class DentystaRepository {

    private final Map<Long, Dentysta> dane = new ConcurrentHashMap<>();
    private final AtomicLong sekwencja = new AtomicLong();

    public Dentysta zapisz(Dentysta dentysta) {
        if (dentysta.getId() == null) {
            dentysta.setId(sekwencja.incrementAndGet());
        }
        dane.put(dentysta.getId(), dentysta);
        return dentysta;
    }

    public Optional<Dentysta> znajdz(Long id) {
        return Optional.ofNullable(id == null ? null : dane.get(id));
    }

    public List<Dentysta> wszyscy() {
        List<Dentysta> lista = new ArrayList<>(dane.values());
        lista.sort(Comparator.comparing(Dentysta::getNazwisko));
        return lista;
    }
}
