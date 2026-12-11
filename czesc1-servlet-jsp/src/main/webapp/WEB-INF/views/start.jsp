<%@ include file="/WEB-INF/views/fragmenty/naglowek.jspf" %>
<div class="naglowek-strony">
    <div>
        <h1>Servlet startowy</h1>
        <%-- requestScope.czas ustawia StartServlet przed forwardem --%>
        <p class="podtytul">Servlet działa. Żądanie obsłużono o ${requestScope.czas}.</p>
    </div>
</div>
<div class="karta formularz">
    <form method="post" action="<c:url value='/start'/>">
        <div class="pole">
            <label for="imie">Twoje imię</label>
            <input id="imie" type="text" name="imie">
        </div>
        <div class="przyciski">
            <button type="submit">Wyślij (POST)</button>
        </div>
    </form>
</div>
<%@ include file="/WEB-INF/views/fragmenty/stopka.jspf" %>
