package pl.merito.dentacare.controller;

/** Pomocnicze metody do odczytu parametrów żądania. */
final class Parametry {

    private Parametry() {
    }

    /** Zamienia tekst na liczbę; dla niepoprawnej wartości zwraca null zamiast rzucać wyjątek. */
    static Long naLong(String wartosc) {
        if (wartosc == null) {
            return null;
        }
        try {
            return Long.valueOf(wartosc.trim());
        } catch (NumberFormatException e) {
            return null;
        }
    }

    static String przytnij(String wartosc) {
        return wartosc == null ? "" : wartosc.trim();
    }
}
