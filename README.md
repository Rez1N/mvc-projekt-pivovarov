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

| Adres | Opis |
|-------|------|
| `/dentacare/` | strona powitalna |
| `/dentacare/start` | servlet startowy (GET – formularz, POST – powitanie) |
| `/dentacare/rejestracja` | formularz rejestracji na wizytę z walidacją (forward przy błędach) |
| `/dentacare/potwierdzenie` | potwierdzenie rejestracji (cel redirect po poprawnym POST) |
| `/dentacare/wizyty` | lista wizyt; `?id=N` – szczegóły wizyty |
| `/dentacare/dentysci` | lista dentystów; `?id=N` – dentysta i jego wizyty (relacja 1:N) |

Widoki znajdują się w `src/main/webapp/WEB-INF/views/` (JSP + Expression Language),
wspólny nagłówek i stopka – w `WEB-INF/views/fragmenty/` (dyrektywa `<%@ include %>`).

Dane przechowywane są w pamięci (repozytoria tworzone przez `AplikacjaListener`);
po uruchomieniu dostępne są przykładowi dentyści i wizyty.

Cykl życia servletu (`init()` / `destroy()`) jest logowany przez `RejestracjaServlet`
do logów Tomcata (`logs/localhost.<data>.log`).
