<%@ include file="/WEB-INF/views/fragmenty/naglowek.jspf" %>
<h1>Servlet startowy</h1>
<%-- requestScope.czas ustawia StartServlet przed forwardem --%>
<p>Servlet działa. Żądanie obsłużono o ${requestScope.czas}.</p>

<form method="post" action="${pageContext.request.contextPath}/start">
    <label for="imie">Twoje imię</label>
    <input id="imie" type="text" name="imie">
    <button type="submit">Wyślij (POST)</button>
</form>
<%@ include file="/WEB-INF/views/fragmenty/stopka.jspf" %>
