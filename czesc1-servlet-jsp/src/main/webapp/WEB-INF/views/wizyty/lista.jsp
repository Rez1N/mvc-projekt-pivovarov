<%@ include file="/WEB-INF/views/fragmenty/naglowek.jspf" %>
<h1>Wizyty</h1>

<form class="filtr" method="get" action="<c:url value='/wizyty'/>">
    <div>
        <label for="q">Pacjent lub zabieg</label>
        <input id="q" type="text" name="q" value="<c:out value='${param.q}'/>" placeholder="np. Kowalski">
    </div>
    <div>
        <label for="dentystaId">Dentysta</label>
        <select id="dentystaId" name="dentystaId">
            <option value="">wszyscy</option>
            <c:forEach var="d" items="${dentysci}">
                <option value="${d.id}" <c:if test="${param.dentystaId == d.id}">selected</c:if>>
                    <c:out value="${d.pelneImie}"/>
                </option>
            </c:forEach>
        </select>
    </div>
    <div>
        <label for="status">Status</label>
        <select id="status" name="status">
            <option value="">wszystkie</option>
            <c:forEach var="s" items="${statusy}">
                <option value="${s}" <c:if test="${param.status == s.name()}">selected</c:if>>${s.etykieta}</option>
            </c:forEach>
        </select>
    </div>
    <div>
        <button type="submit">Szukaj</button>
        <a class="przycisk drugi" href="<c:url value='/wizyty'/>">Wyczyść</a>
    </div>
</form>

<c:choose>
    <c:when test="${empty wizyty}">
        <p>Brak wizyt spełniających kryteria wyszukiwania.</p>
    </c:when>
    <c:otherwise>
        <table>
            <thead>
            <tr><th>Data</th><th>Godzina</th><th>Pacjent</th><th>Zabieg</th><th>Dentysta</th><th>Status</th><th></th></tr>
            </thead>
            <tbody>
            <c:forEach var="w" items="${wizyty}">
                <c:url var="szczegolyUrl" value="/wizyty/szczegoly">
                    <c:param name="id" value="${w.id}"/>
                </c:url>
                <tr>
                    <td>${w.data}</td>
                    <td>${w.godzina}</td>
                    <td><c:out value="${w.pacjent}"/></td>
                    <td><c:out value="${w.zabieg}"/></td>
                    <td><c:out value="${w.dentysta.pelneImie}"/></td>
                    <td>
                        <c:choose>
                            <c:when test="${w.status == 'ZAPLANOWANA'}"><span class="status plan">${w.status.etykieta}</span></c:when>
                            <c:when test="${w.status == 'ZAKONCZONA'}"><span class="status koniec">${w.status.etykieta}</span></c:when>
                            <c:otherwise><span class="status odwolana">${w.status.etykieta}</span></c:otherwise>
                        </c:choose>
                    </td>
                    <td><a href="${szczegolyUrl}">Szczegóły</a></td>
                </tr>
            </c:forEach>
            </tbody>
        </table>
        <p>Liczba wizyt: ${wizyty.size()}</p>
    </c:otherwise>
</c:choose>

<p><a class="przycisk" href="<c:url value='/wizyty/nowa'/>">Dodaj wizytę</a></p>
<%@ include file="/WEB-INF/views/fragmenty/stopka.jspf" %>
