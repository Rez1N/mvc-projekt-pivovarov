<%@ include file="/WEB-INF/views/fragmenty/naglowek.jspf" %>
<div class="naglowek-strony">
    <div>
        <h1>Wizyty</h1>
        <p class="podtytul">Terminarz wszystkich wizyt w przychodni</p>
    </div>
    <a class="przycisk" href="<c:url value='/wizyty/nowa'/>">+ Dodaj wizytę</a>
</div>

<div class="karta">
    <form class="filtr cztery" method="get" action="<c:url value='/wizyty'/>">
        <div>
            <label for="q">Pacjent lub zabieg</label>
            <input id="q" type="text" name="q" value="<c:out value='${param.q}'/>" placeholder="np. Kowalski">
        </div>
        <div>
            <label for="dentystaId">Dentysta</label>
            <select id="dentystaId" name="dentystaId">
                <option value="">wszyscy</option>
                <c:forEach var="d" items="${dentysci}">
                    <option value="${d.id}" <c:if test="${param.dentystaId == d.id}">selected</c:if>><c:out value="${d.pelneImie}"/></option>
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
        <div class="przyciski">
            <button type="submit">Szukaj</button>
            <a class="przycisk drugi" href="<c:url value='/wizyty'/>">Wyczyść</a>
        </div>
    </form>

    <c:choose>
        <c:when test="${empty wizyty}">
            <p>Brak wizyt spełniających kryteria wyszukiwania.</p>
        </c:when>
        <c:otherwise>
            <div class="tabela">
                <table>
                    <thead>
                    <tr><th>Termin</th><th>Pacjent</th><th>Zabieg</th><th>Dentysta</th><th>Status</th><th></th></tr>
                    </thead>
                    <tbody>
                    <c:forEach var="w" items="${wizyty}">
                        <c:url var="szczegolyUrl" value="/wizyty/szczegoly">
                            <c:param name="id" value="${w.id}"/>
                        </c:url>
                        <tr>
                            <td class="nowrap"><strong>${w.dataTekst}</strong>
                                <span class="drugi-wiersz">godz. ${w.godzina}</span></td>
                            <td><strong><c:out value="${w.pacjent}"/></strong>
                                <span class="drugi-wiersz">tel. <c:out value="${w.telefon}"/></span></td>
                            <td><c:out value="${w.zabieg}"/></td>
                            <td><c:out value="${w.dentysta.pelneImie}"/></td>
                            <td><c:set var="s" value="${w.status}"/><%@ include file="/WEB-INF/views/fragmenty/status.jspf" %></td>
                            <td class="nowrap"><a href="${szczegolyUrl}">Szczegóły →</a></td>
                        </tr>
                    </c:forEach>
                    </tbody>
                </table>
            </div>
            <p class="wyniki">Liczba wizyt: ${wizyty.size()}</p>
        </c:otherwise>
    </c:choose>
</div>
<%@ include file="/WEB-INF/views/fragmenty/stopka.jspf" %>
