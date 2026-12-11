# DentaCare – system obsługi wizyt w przychodni stomatologicznej

Projekt zaliczeniowy z przedmiotu **Programowanie aplikacji internetowych MVC** (ćwiczenia, mgr inż. Piotr Szymański).

- **Autor:** Danylo Pivovarov, nr albumu 165110
- **Temat:** przychodnia stomatologiczna – dentyści i wizyty pacjentów (relacja 1:N)

## Struktura repozytorium

```
mvc-projekt-pivovarov/
├── czesc1-servlet-jsp/   projekt Maven (war) – Servlet + JSP + JSTL, Tomcat
├── czesc2-spring-boot/   projekt Spring Boot + Thymeleaf (od etapu 6)
├── docs/                 dokumentacja (DOCX + PDF), zrzuty ekranu (zrzuty/), diagram (build/)
├── docker-compose.yml    uruchomienie obu części w Dockerze (każda część ma własny Dockerfile)
├── .gitignore
└── README.md
```

## Dokumentacja

- [docs/Pivovarov_Danylo_dokumentacja.pdf](docs/Pivovarov_Danylo_dokumentacja.pdf) (wersja edytowalna: `.docx`)
- zrzuty ekranu obu części: [docs/zrzuty](docs/zrzuty)

## Funkcje

- lista wizyt z wyszukiwaniem po pacjencie/zabiegu oraz filtrami dentysty i statusu,
- dodawanie, edycja, podgląd i usuwanie wizyt (pełny CRUD) z walidacją formularza,
- lista dentystów i terminarz każdego dentysty (relacja Dentysta 1:N Wizyta),
- w części II dodatkowo: sortowanie i stronicowanie, komunikaty flash, strony błędów 404/500, testy.

## Jak uruchomić projekt

Najpierw pobierz repozytorium:

```bash
git clone https://github.com/Rez1N/mvc-projekt-pivovarov.git
cd mvc-projekt-pivovarov
```

Do wyboru są dwa sposoby: **Docker** (nie trzeba instalować Javy, Mavena ani Tomcata)
albo **uruchomienie lokalne**.

### Sposób 1 – Docker (obie części naraz)

Wymagany jest tylko [Docker Desktop](https://www.docker.com/products/docker-desktop/)
(lub Docker Engine z wtyczką Compose).

```bash
docker compose up --build
```

Pierwsze budowanie trwa kilka minut (pobieranie obrazów i zależności Mavena, w części II
uruchamiane są też testy). Po starcie:

| Część | Adres |
|-------|-------|
| I – Servlet + JSP (Tomcat 10.1) | <http://localhost:8081/dentacare/> |
| II – Spring Boot + Thymeleaf | <http://localhost:8080/> |

Zatrzymanie: `Ctrl+C`, a następnie `docker compose down`.

Każdą część można też zbudować i uruchomić osobno:

```bash
docker build -t dentacare-czesc1 ./czesc1-servlet-jsp
docker run --rm -p 8081:8080 dentacare-czesc1      # http://localhost:8081/dentacare/

docker build -t dentacare-czesc2 ./czesc2-spring-boot
docker run --rm -p 8080:8080 dentacare-czesc2      # http://localhost:8080/
```

Obrazy budowane są wieloetapowo: etap `maven:3.9-eclipse-temurin-21` kompiluje projekt,
a obraz końcowy zawiera tylko wynik – plik `dentacare.war` na `tomcat:10.1-jdk21-temurin`
(część I) albo plik JAR na `eclipse-temurin:21-jre` (część II).

### Sposób 2 – uruchomienie lokalne

Wymagania:

- JDK 21
- Apache Maven 3.9+ (w części II można użyć dołączonego Maven Wrappera)
- Apache Tomcat 10.1+ (tylko część I)

Obie części lokalnie używają portu 8080, więc uruchamiaj je pojedynczo
(szczegóły poniżej, w opisie każdej części).

| Krok | Część I | Część II |
|------|---------|----------|
| 1. katalog | `cd czesc1-servlet-jsp` | `cd czesc2-spring-boot` |
| 2. budowanie | `mvn clean package` | `mvn clean package` (lub `mvnw.cmd` / `./mvnw`) |
| 3. start | skopiuj `target/dentacare.war` do `webapps/` Tomcata, uruchom `bin/startup.bat` / `bin/startup.sh` | `mvn spring-boot:run` lub `java -jar target/dentacare-0.0.1-SNAPSHOT.jar` |
| 4. adres | <http://localhost:8080/dentacare/> | <http://localhost:8080/> |
| zatrzymanie | `bin/shutdown.bat` / `bin/shutdown.sh` | `Ctrl+C` |

## Część I – Servlet + JSP

```bash
cd czesc1-servlet-jsp
mvn clean package
```

Powstaje plik `target/dentacare.war`. Należy go skopiować do katalogu `webapps/` serwera Tomcat
i uruchomić serwer (`bin/startup.bat` lub `bin/startup.sh`).
Można też uruchomić projekt z IntelliJ IDEA (konfiguracja *Tomcat Server → Local*, artefakt `dentacare-servlet:war`).

Adres aplikacji: <http://localhost:8080/dentacare/>

| Adres | Metoda | Opis |
|-------|--------|------|
| `/dentacare/` | GET | strona główna |
| `/dentacare/start` | GET / POST | servlet startowy (formularz i powitanie) |
| `/dentacare/info` | GET | servlet informacyjny: serwer, żądanie, sesja (licznik odwiedzin w atrybucie sesji), dane aplikacji |
| `/dentacare/cykl-zycia` | GET | servlet demonstrujący cykl życia `init()` → `service()` → `destroy()` |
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

Cykl życia servletu pokazuje `CyklZyciaServlet` (`/cykl-zycia`): `init()` wywoływane raz przy starcie
(`loadOnStartup = 1`), licznik żądań wspólny dla jednej instancji, `destroy()` przy zatrzymaniu serwera.
Wszystkie etapy (a także `init()` / `destroy()` w `WizytaServlet`) trafiają do logów Tomcata
(`logs/localhost.<data>.log`).

## Część II – Spring Boot + Thymeleaf

Projekt wygenerowany w [start.spring.io](https://start.spring.io) (Maven, Java 21,
startery: Spring Web, Thymeleaf, Validation, DevTools); wersja Spring Boot ustawiona na 3.5.16.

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
| `/api/wizyty` | GET | `WizytaApiController.lista()` (`@RestController`) | lista wizyt w formacie JSON, opcjonalnie `?q=` |

Pakiety części II: `controller` (kontrolery Spring MVC), `service` (logika, wstrzykiwanie przez konstruktor),
`repository` (dane w pamięci, beany `@Repository`), `model` (klasy przeniesione z części I),
`config` (dane startowe, zegar).

Walidacja: adnotacje Bean Validation w `WizytaForm` (`@NotBlank`, `@Size`, `@Pattern`, `@NotNull`)
oraz reguły biznesowe w `WizytaService.sprawdzReguly()` (godziny pracy przychodni, data zaplanowanej
wizyty nie z przeszłości). Po zapisie – Post/Redirect/Get z komunikatem flash.

Rozszerzenia: sortowanie i stronicowanie listy wizyt (5 na stronę). Wspólny układ stron: `templates/fragmenty/uklad.html`.

### Obsługa błędów

`GlobalnaObslugaBledow` (`@ControllerAdvice`) zamienia wyjątki na strony w układzie aplikacji:
brak wizyty/dentysty, nieistniejący adres i niepoprawne id → `bledy/404.html` (status 404),
każdy inny wyjątek → `bledy/500.html` (status 500, szczegóły tylko w logu).
Szablony `templates/error/404.html` i `error/500.html` obsługują błędy spoza kontrolerów.

### Testy

```bash
cd czesc2-spring-boot
mvn test
```

- `WizytaServiceTest` – testy jednostkowe serwisu (reguły walidacji, zapis i edycja, usuwanie,
  wyszukiwanie z sortowaniem i stronicowaniem); stały zegar zamiast bieżącej daty,
- `WizytaControllerTest` – testy kontrolera przez MockMvc (lista, wyszukiwanie, błędy formularza,
  PRG z komunikatem flash, strona 404),
- `WizytaApiControllerTest` – endpoint REST `/api/wizyty` (odpowiedź JSON, filtrowanie parametrem `q`),
- `DentacareApplicationTests` – uruchomienie kontekstu Springa.

## Etapy (tagi Git)

| Tag | Zakres |
|-----|--------|
| `etap-01` | projekt war, pierwszy servlet `@WebServlet` (doGet/doPost) |
| `etap-02` | formularz, walidacja po stronie serwera, redirect/forward, cykl życia servletu |
| `etap-03` | widoki JSP, EL, wspólny nagłówek i stopka |
| `etap-04` | model, repozytoria w pamięci, servlety-kontrolery, relacja 1:N |
| `etap-05` | JSTL, pełny CRUD, wyszukiwanie – koniec części I |
| `etap-06` | projekt Spring Boot, pierwszy `@Controller` i widok Thymeleaf |
| `etap-07` | warstwy controller/service/repository/model, DI przez konstruktor, układ Thymeleaf |
| `etap-08` | CRUD, Bean Validation, PRG, wyszukiwanie, sortowanie, stronicowanie |
| `etap-09` | strony błędów, `@ControllerAdvice`, testy, README |
| `v1.0-final` | wersja końcowa: nowy wygląd, servlety `/info` i `/cykl-zycia`, `@RestController`, Docker, dokumentacja i zrzuty ekranu |
