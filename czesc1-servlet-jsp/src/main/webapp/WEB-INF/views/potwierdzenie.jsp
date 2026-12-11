<%@ include file="/WEB-INF/views/fragmenty/naglowek.jspf" %>
<h1>Wizyta zarejestrowana</h1>
<%-- sessionScope.rejestracja – dane zapisane w sesji przed przekierowaniem --%>
<dl>
    <dt>Pacjent</dt><dd>${sessionScope.rejestracja.imie} ${sessionScope.rejestracja.nazwisko}</dd>
    <dt>Telefon</dt><dd>${sessionScope.rejestracja.telefon}</dd>
    <dt>Data wizyty</dt><dd>${sessionScope.rejestracja.data}</dd>
</dl>
<p><a class="przycisk" href="${pageContext.request.contextPath}/rejestracja">Zarejestruj kolejną wizytę</a></p>
<%@ include file="/WEB-INF/views/fragmenty/stopka.jspf" %>
