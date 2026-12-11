package pl.merito.dentacare.service;

import java.util.List;

/**
 * Jedna strona wyników (stronicowanie listy).
 *
 * @param elementy  elementy na bieżącej stronie
 * @param numer     numer strony liczony od 1
 * @param liczbaStron łączna liczba stron (co najmniej 1)
 * @param wszystkich łączna liczba elementów
 */
public record Strona<T>(List<T> elementy, int numer, int liczbaStron, int wszystkich) {

    public static <T> Strona<T> z(List<T> wszystkie, int numer, int rozmiar) {
        int liczbaStron = Math.max(1, (wszystkie.size() + rozmiar - 1) / rozmiar);
        int n = Math.min(Math.max(1, numer), liczbaStron);
        int od = (n - 1) * rozmiar;
        int dopo = Math.min(od + rozmiar, wszystkie.size());
        return new Strona<>(wszystkie.subList(od, dopo), n, liczbaStron, wszystkie.size());
    }

    public boolean isPoprzednia() {
        return numer > 1;
    }

    public boolean isNastepna() {
        return numer < liczbaStron;
    }
}
