<%@ include file="/WEB-INF/views/fragmenty/naglowek.jspf" %>
<h1>DentaCare</h1>
<p>System obsługi wizyt w przychodni stomatologicznej: rejestracja pacjentów, terminarz dentystów
   i statusy wizyt.</p>
<p>
    <a class="przycisk" href="<c:url value='/wizyty'/>">Przeglądaj wizyty</a>
    <a class="przycisk" href="<c:url value='/wizyty/nowa'/>">Zarejestruj wizytę</a>
    <a class="przycisk drugi" href="<c:url value='/dentysci'/>">Dentyści</a>
    <a class="przycisk drugi" href="<c:url value='/start'/>">Servlet startowy</a>
</p>
<%@ include file="/WEB-INF/views/fragmenty/stopka.jspf" %>
