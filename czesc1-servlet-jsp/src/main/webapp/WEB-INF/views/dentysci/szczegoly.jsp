<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ include file="/WEB-INF/views/fragmenty/naglowek.jspf" %>
<h1>${dentysta.pelneImie}</h1>
<dl>
    <dt>Specjalizacja</dt><dd>${dentysta.specjalizacja}</dd>
    <dt>Gabinet</dt><dd>${dentysta.gabinet}</dd>
</dl>

<h2>Wizyty dentysty</h2>
<table>
    <thead>
    <tr><th>Data</th><th>Godzina</th><th>Pacjent</th><th>Zabieg</th><th>Status</th></tr>
    </thead>
    <tbody>
    <c:forEach var="w" items="${wizyty}">
        <tr>
            <td>${w.data}</td>
            <td>${w.godzina}</td>
            <td><a href="${pageContext.request.contextPath}/wizyty?id=${w.id}">${w.pacjent}</a></td>
            <td>${w.zabieg}</td>
            <td>${w.status.etykieta}</td>
        </tr>
    </c:forEach>
    </tbody>
</table>
<p><a class="przycisk drugi" href="${pageContext.request.contextPath}/dentysci">Wróć do listy</a></p>
<%@ include file="/WEB-INF/views/fragmenty/stopka.jspf" %>
