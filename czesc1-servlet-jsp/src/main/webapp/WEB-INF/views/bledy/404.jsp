<%@ include file="/WEB-INF/views/fragmenty/naglowek.jspf" %>
<%-- Strona błędu 404 (web.xml: error-page); atrybuty ustawia kontener przy przekazaniu do strony błędu --%>
<div class="karta strona-bledu">
    <div class="kod">404</div>
    <h1>Nie znaleziono</h1>
    <p><c:out value="${empty requestScope['jakarta.servlet.error.message'] ? 'Strona o tym adresie nie istnieje.' : requestScope['jakarta.servlet.error.message']}"/></p>
    <p>Adres: <code><c:out value="${requestScope['jakarta.servlet.error.request_uri']}"/></code></p>
    <div class="przyciski">
        <a class="przycisk" href="<c:url value='/wizyty'/>">Lista wizyt</a>
        <a class="przycisk drugi" href="<c:url value='/'/>">Strona główna</a>
    </div>
</div>
<%@ include file="/WEB-INF/views/fragmenty/stopka.jspf" %>
