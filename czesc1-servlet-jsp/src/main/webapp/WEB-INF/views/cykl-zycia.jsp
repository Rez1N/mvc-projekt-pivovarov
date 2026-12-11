<%@ include file="/WEB-INF/views/fragmenty/naglowek.jspf" %>
<div class="naglowek-strony">
    <div>
        <h1>Cykl życia servletu</h1>
        <p class="podtytul"><c:out value="${opis}"/>: <code>init()</code> → <code>service()</code> → <code>destroy()</code></p>
    </div>
    <a class="przycisk" href="<c:url value='/cykl-zycia'/>">Odśwież (kolejne żądanie)</a>
</div>
<div class="karta">
    <dl>
        <dt>init() wywołano</dt>
        <dd>${czasInicjalizacji} – raz, przy starcie aplikacji (loadOnStartup = 1)</dd>
        <dt>Numer żądania</dt>
        <dd>${numerZadania} – licznik rośnie przy każdym żądaniu, bo kontener używa jednej instancji</dd>
        <dt>Instancja servletu</dt>
        <dd><code>${instancja}</code> – ten sam identyfikator po każdym odświeżeniu</dd>
        <dt>Wątek</dt>
        <dd><c:out value="${watek}"/> – każde żądanie może być obsługiwane przez inny wątek</dd>
        <dt>destroy()</dt>
        <dd>wywoływane przy zatrzymaniu serwera lub aplikacji – wpis z liczbą żądań trafia do logu</dd>
    </dl>
</div>
<%@ include file="/WEB-INF/views/fragmenty/stopka.jspf" %>
