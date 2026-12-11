<%@ include file="/WEB-INF/views/fragmenty/naglowek.jspf" %>
<h1>Dentyści</h1>
<table>
    <thead>
    <tr><th>Imię i nazwisko</th><th>Specjalizacja</th><th>Gabinet</th><th></th></tr>
    </thead>
    <tbody>
    <c:forEach var="d" items="${dentysci}">
        <c:url var="dentystaUrl" value="/dentysci"><c:param name="id" value="${d.id}"/></c:url>
        <tr>
            <td><c:out value="${d.pelneImie}"/></td>
            <td><c:out value="${d.specjalizacja}"/></td>
            <td>${d.gabinet}</td>
            <td><a href="${dentystaUrl}">Wizyty</a></td>
        </tr>
    </c:forEach>
    </tbody>
</table>
<%@ include file="/WEB-INF/views/fragmenty/stopka.jspf" %>
