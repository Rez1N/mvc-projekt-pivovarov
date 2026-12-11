<%@ include file="/WEB-INF/views/fragmenty/naglowek.jspf" %>
<h1>Rejestracja na wizytę</h1>
<%-- param.* – wartości wpisane przez użytkownika, requestScope.bledy – komunikaty z kontrolera --%>
<form method="post" action="${pageContext.request.contextPath}/rejestracja">
    <label for="imie">Imię</label>
    <input id="imie" type="text" name="imie" value="${param.imie}">
    <span class="blad">${requestScope.bledy.imie}</span>

    <label for="nazwisko">Nazwisko</label>
    <input id="nazwisko" type="text" name="nazwisko" value="${param.nazwisko}">
    <span class="blad">${requestScope.bledy.nazwisko}</span>

    <label for="telefon">Telefon</label>
    <input id="telefon" type="text" name="telefon" value="${param.telefon}">
    <span class="blad">${requestScope.bledy.telefon}</span>

    <label for="data">Data wizyty</label>
    <input id="data" type="date" name="data" value="${param.data}">
    <span class="blad">${requestScope.bledy.data}</span>

    <div><button type="submit">Zarejestruj</button></div>
</form>
<%@ include file="/WEB-INF/views/fragmenty/stopka.jspf" %>
