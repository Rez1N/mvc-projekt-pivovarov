<%@ include file="/WEB-INF/views/fragmenty/naglowek.jspf" %>
<h1><c:out value="${dentysta.pelneImie}"/></h1>
<dl>
    <dt>Specjalizacja</dt><dd><c:out value="${dentysta.specjalizacja}"/></dd>
    <dt>Gabinet</dt><dd>${dentysta.gabinet}</dd>
</dl>

<h2>Wizyty dentysty</h2>
<c:choose>
    <c:when test="${empty wizyty}">
        <p>Dentysta nie ma jeszcze żadnych wizyt.</p>
    </c:when>
    <c:otherwise>
        <table>
            <thead>
            <tr><th>Data</th><th>Godzina</th><th>Pacjent</th><th>Zabieg</th><th>Status</th></tr>
            </thead>
            <tbody>
            <c:forEach var="w" items="${wizyty}">
                <c:url var="wizytaUrl" value="/wizyty/szczegoly"><c:param name="id" value="${w.id}"/></c:url>
                <tr>
                    <td>${w.data}</td>
                    <td>${w.godzina}</td>
                    <td><a href="${wizytaUrl}"><c:out value="${w.pacjent}"/></a></td>
                    <td><c:out value="${w.zabieg}"/></td>
                    <td>${w.status.etykieta}</td>
                </tr>
            </c:forEach>
            </tbody>
        </table>
    </c:otherwise>
</c:choose>
<p><a class="przycisk drugi" href="<c:url value='/dentysci'/>">Wróć do listy</a></p>
<%@ include file="/WEB-INF/views/fragmenty/stopka.jspf" %>
