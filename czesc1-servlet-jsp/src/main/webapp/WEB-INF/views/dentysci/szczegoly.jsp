<%@ include file="/WEB-INF/views/fragmenty/naglowek.jspf" %>
<div class="naglowek-strony">
    <div class="osoba">
        <span class="awatar duzy"><c:out value="${dentysta.inicjaly}"/></span>
        <div>
            <h1><c:out value="${dentysta.pelneImie}"/></h1>
            <p class="podtytul"><c:out value="${dentysta.specjalizacja}"/> · gabinet ${dentysta.gabinet}</p>
        </div>
    </div>
    <a class="przycisk drugi" href="<c:url value='/dentysci'/>">← Wszyscy dentyści</a>
</div>
<div class="karta">
    <h2>Wizyty dentysty</h2>
    <c:choose>
        <c:when test="${empty wizyty}">
            <p>Dentysta nie ma jeszcze żadnych wizyt.</p>
        </c:when>
        <c:otherwise>
            <div class="tabela">
                <table>
                    <thead><tr><th>Termin</th><th>Pacjent</th><th>Zabieg</th><th>Status</th></tr></thead>
                    <tbody>
                    <c:forEach var="w" items="${wizyty}">
                        <c:url var="wizytaUrl" value="/wizyty/szczegoly"><c:param name="id" value="${w.id}"/></c:url>
                        <tr>
                            <td class="nowrap"><strong>${w.dataTekst}</strong>
                                <span class="drugi-wiersz">godz. ${w.godzina}</span></td>
                            <td><a href="${wizytaUrl}"><c:out value="${w.pacjent}"/></a></td>
                            <td><c:out value="${w.zabieg}"/></td>
                            <td><c:set var="s" value="${w.status}"/><%@ include file="/WEB-INF/views/fragmenty/status.jspf" %></td>
                        </tr>
                    </c:forEach>
                    </tbody>
                </table>
            </div>
        </c:otherwise>
    </c:choose>
</div>
<%@ include file="/WEB-INF/views/fragmenty/stopka.jspf" %>
