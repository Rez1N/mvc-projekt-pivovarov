<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ include file="/WEB-INF/views/fragmenty/naglowek.jspf" %>
<h1>Dentyści</h1>
<table>
    <thead>
    <tr><th>Imię i nazwisko</th><th>Specjalizacja</th><th>Gabinet</th><th></th></tr>
    </thead>
    <tbody>
    <c:forEach var="d" items="${dentysci}">
        <tr>
            <td>${d.pelneImie}</td>
            <td>${d.specjalizacja}</td>
            <td>${d.gabinet}</td>
            <td><a href="${pageContext.request.contextPath}/dentysci?id=${d.id}">Wizyty</a></td>
        </tr>
    </c:forEach>
    </tbody>
</table>
<%@ include file="/WEB-INF/views/fragmenty/stopka.jspf" %>
