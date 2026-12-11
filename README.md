# DentaCare – system obsługi wizyt w przychodni stomatologicznej

Projekt zaliczeniowy z przedmiotu **Programowanie aplikacji internetowych MVC** (ćwiczenia, mgr inż. Piotr Szymański).

- **Autor:** Danylo Pivovarov, nr albumu 165110
- **Temat:** przychodnia stomatologiczna – dentyści i wizyty pacjentów (relacja 1:N)

## Struktura repozytorium

```
mvc-projekt-pivovarov/
├── czesc1-servlet-jsp/   projekt Maven (war) – Servlet + JSP + JSTL, Tomcat
├── czesc2-spring-boot/   projekt Spring Boot + Thymeleaf (od etapu 6)
├── docs/                 dokumentacja i zrzuty ekranu
└── README.md
```

## Wymagania

- JDK 21
- Apache Maven 3.9+
- Apache Tomcat 10.1+ (część I)

## Część I – Servlet + JSP

```bash
cd czesc1-servlet-jsp
mvn clean package
```

Powstaje plik `target/dentacare.war`. Należy go skopiować do katalogu `webapps/` serwera Tomcat
i uruchomić serwer (`bin/startup.bat` lub `bin/startup.sh`).
Można też uruchomić projekt z IntelliJ IDEA (konfiguracja *Tomcat Server → Local*, artefakt `dentacare:war`).

Adres aplikacji: <http://localhost:8080/dentacare/>

| Adres | Metoda | Opis |
|-------|--------|------|
| `/dentacare/` | GET | strona główna |
| `/dentacare/start` | GET / POST | servlet startowy (formularz i powitanie) |
| `/dentacare/wizyty` | GET | lista wizyt z wyszukiwaniem (`q`) i filtrami (`dentystaId`, `status`) |
| `/dentacare/wizyty/szczegoly?id=N` | GET | szczegóły wizyty |
| `/dentacare/wizyty/nowa` | GET / POST | formularz nowej wizyty / zapis |
| `/dentacare/wizyty/edytuj?id=N` | GET / POST | edycja wizyty / zapis zmian |
| `/dentacare/wizyty/usun` | POST | usunięcie wizyty |
| `/dentacare/dentysci` | GET | lista dentystów; `?id=N` – dentysta i jego wizyty (relacja 1:N) |

Po poprawnym zapisie stosowany jest wzorzec Post/Redirect/Get, przy błędach walidacji
formularz wyświetla się ponownie z wpisanymi danymi i komunikatami.

Widoki znajdują się w `src/main/webapp/WEB-INF/views/` (JSP + Expression Language + JSTL, bez skryptletów),
wspólny nagłówek i stopka – w `WEB-INF/views/fragmenty/` (dyrektywa `<%@ include %>`).

Dane przechowywane są w pamięci (repozytoria tworzone przez `AplikacjaListener`);
po uruchomieniu dostępne są przykładowi dentyści i wizyty.

Cykl życia servletu (`init()` / `destroy()`) jest logowany przez `WizytaServlet`
do logów Tomcata (`logs/localhost.<data>.log`).

## Część II – Spring Boot + Thymeleaf

Projekt wygenerowany w [start.spring.io](https://start.spring.io) (Maven, Java 21, Spring Boot 3.5,
startery: Spring Web, Thymeleaf, Validation, DevTools).

```bash
cd czesc2-spring-boot
mvn spring-boot:run
```

Zamiast `mvn` można użyć dołączonego Maven Wrappera: `./mvnw spring-boot:run` (Linux/macOS)
lub `mvnw.cmd spring-boot:run` (Windows).

Adres aplikacji: <http://localhost:8080/>
(część I i część II domyślnie używają portu 8080 – uruchamiaj je pojedynczo).

| Adres | Metoda | Kontroler | Opis |
|-------|--------|-----------|------|
| `/` | GET | `StronaGlownaController.stronaGlowna()` | strona główna |
| `/wizyty` | GET | `WizytaController.lista()` | lista wizyt: wyszukiwanie (`q`, `dentystaId`, `status`), sortowanie (`sort`), stronicowanie (`strona`) |
| `/wizyty/{id}` | GET | `WizytaController.szczegoly()` | szczegóły wizyty |
| `/wizyty/nowa` | GET / POST | `nowa()` / `dodaj()` | formularz nowej wizyty / zapis |
| `/wizyty/{id}/edytuj` | GET / POST | `edytuj()` / `zapiszZmiany()` | edycja wizyty / zapis zmian |
| `/wizyty/{id}/usun` | POST | `usun()` | usunięcie wizyty |
| `/dentysci` | GET | `DentystaController.lista()` | lista dentystów |
| `/dentysci/{id}` | GET | `DentystaController.szczegoly()` | dentysta i jego wizyty (relacja 1:N) |

Pakiety części II: `controller` (kontrolery Spring MVC), `service` (logika, wstrzykiwanie przez konstruktor),
`repository` (dane w pamięci, beany `@Repository`), `model` (klasy przeniesione z części I),
`config` (dane startowe, zegar).

Walidacja: adnotacje Bean Validation w `WizytaForm` (`@NotBlank`, `@Size`, `@Pattern`, `@NotNull`)
oraz reguły biznesowe w `WizytaService.sprawdzReguly()` (godziny pracy przychodni, data zaplanowanej
wizyty nie z przeszłości). Po zapisie – Post/Redirect/Get z komunikatem flash.

Rozszerzenia: sortowanie i stronicowanie listy wizyt (5 na stronę). Wspólny układ stron: `templates/fragmenty/uklad.html`.
