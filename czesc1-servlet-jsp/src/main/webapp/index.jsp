<%@ include file="/WEB-INF/views/fragmenty/naglowek.jspf" %>
<section class="powitanie">
    <h1>Przychodnia DentaCare</h1>
    <p>Terminarz wizyt w jednym miejscu: rejestracja pacjentów, grafik dentystów i statusy wizyt.</p>
    <div class="przyciski">
        <a class="przycisk" href="<c:url value='/wizyty/nowa'/>">Zarejestruj wizytę</a>
        <a class="przycisk drugi" href="<c:url value='/wizyty'/>">Przeglądaj wizyty</a>
    </div>
</section>
<section class="funkcje">
    <a class="kafelek" href="<c:url value='/wizyty'/>">
        <span class="ikona">📅</span>
        <h2>Wizyty</h2>
        <p>Wyszukiwanie po pacjencie i zabiegu oraz filtry dentysty i statusu.</p>
    </a>
    <a class="kafelek" href="<c:url value='/dentysci'/>">
        <span class="ikona">🦷</span>
        <h2>Dentyści</h2>
        <p>Specjalizacje, gabinety i terminarz każdego lekarza.</p>
    </a>
    <a class="kafelek" href="<c:url value='/start'/>">
        <span class="ikona">⚙️</span>
        <h2>Servlet startowy</h2>
        <p>Pierwszy servlet projektu: obsługa żądań GET i POST.</p>
    </a>
</section>
<p class="male">Wersja Servlet + JSP + JSTL &middot;
    <a href="<c:url value='/info'/>">Informacje o aplikacji</a> &middot;
    <a href="<c:url value='/cykl-zycia'/>">Cykl życia servletu</a></p>
<%@ include file="/WEB-INF/views/fragmenty/stopka.jspf" %>
