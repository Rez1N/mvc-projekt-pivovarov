<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ include file="/WEB-INF/views/fragmenty/naglowek.jspf" %>
<h1>Wizyty</h1>
<table>
    <thead>
    <tr><th>Data</th><th>Godzina</th><th>Pacjent</th><th>Zabieg</th><th>Dentysta</th><th>Status</th><th></th></tr>
    </thead>
    <tbody>
    <c:forEach var="w" items="${wizyty}">
        <tr>
            <td>${w.data}</td>
            <td>${w.godzina}</td>
            <td>${w.pacjent}</td>
            <td>${w.zabieg}</td>
            <td>${w.dentysta.pelneImie}</td>
            <td>${w.status.etykieta}</td>
            <td><a href="${pageContext.request.contextPath}/wizyty?id=${w.id}">Szczegóły</a></td>
        </tr>
    </c:forEach>
    </tbody>
</table>
<%@ include file="/WEB-INF/views/fragmenty/stopka.jspf" %>
