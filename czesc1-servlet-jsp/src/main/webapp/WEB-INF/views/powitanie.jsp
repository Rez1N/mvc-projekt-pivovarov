<%@ include file="/WEB-INF/views/fragmenty/naglowek.jspf" %>
<div class="karta strona-bledu">
    <%-- param.imie – obiekt predefiniowany EL z parametrami żądania --%>
    <div class="ikona">👋</div>
    <h1>Witaj, <c:out value="${empty param.imie ? 'Gościu' : param.imie}"/>!</h1>
    <p>Obsłużono żądanie POST.</p>
    <div class="przyciski">
        <a class="przycisk drugi" href="<c:url value='/start'/>">← Wróć (GET)</a>
    </div>
</div>
<%@ include file="/WEB-INF/views/fragmenty/stopka.jspf" %>
