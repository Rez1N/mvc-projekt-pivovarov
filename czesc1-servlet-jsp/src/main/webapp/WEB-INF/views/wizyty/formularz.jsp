<%@ include file="/WEB-INF/views/fragmenty/naglowek.jspf" %>
<%-- ten sam widok służy do dodawania (id puste) i edycji (id ustawione) --%>
<c:choose>
    <c:when test="${empty id}">
        <h1>Nowa wizyta</h1>
        <c:url var="akcja" value="/wizyty/nowa"/>
    </c:when>
    <c:otherwise>
        <h1>Edycja wizyty nr ${id}</h1>
        <c:url var="akcja" value="/wizyty/edytuj"><c:param name="id" value="${id}"/></c:url>
    </c:otherwise>
</c:choose>

<c:set var="p" value="${formularz.pola}"/>
<c:set var="b" value="${formularz.bledy}"/>

<form method="post" action="${akcja}">
    <label for="pacjentImie">Imię pacjenta</label>
    <input id="pacjentImie" type="text" name="pacjentImie" value="<c:out value='${p.pacjentImie}'/>">
    <c:if test="${not empty b.pacjentImie}"><span class="blad">${b.pacjentImie}</span></c:if>

    <label for="pacjentNazwisko">Nazwisko pacjenta</label>
    <input id="pacjentNazwisko" type="text" name="pacjentNazwisko" value="<c:out value='${p.pacjentNazwisko}'/>">
    <c:if test="${not empty b.pacjentNazwisko}"><span class="blad">${b.pacjentNazwisko}</span></c:if>

    <label for="telefon">Telefon (9 cyfr)</label>
    <input id="telefon" type="text" name="telefon" value="<c:out value='${p.telefon}'/>">
    <c:if test="${not empty b.telefon}"><span class="blad">${b.telefon}</span></c:if>

    <label for="data">Data</label>
    <input id="data" type="date" name="data" value="<c:out value='${p.data}'/>">
    <c:if test="${not empty b.data}"><span class="blad">${b.data}</span></c:if>

    <label for="godzina">Godzina (08:00–19:30)</label>
    <input id="godzina" type="time" name="godzina" value="<c:out value='${p.godzina}'/>">
    <c:if test="${not empty b.godzina}"><span class="blad">${b.godzina}</span></c:if>

    <label for="zabieg">Zabieg</label>
    <input id="zabieg" type="text" name="zabieg" value="<c:out value='${p.zabieg}'/>">
    <c:if test="${not empty b.zabieg}"><span class="blad">${b.zabieg}</span></c:if>

    <label for="dentystaId">Dentysta</label>
    <select id="dentystaId" name="dentystaId">
        <option value="">– wybierz –</option>
        <c:forEach var="d" items="${dentysci}">
            <option value="${d.id}" <c:if test="${p.dentystaId == d.id}">selected</c:if>>
                <c:out value="${d.pelneImie} – ${d.specjalizacja}"/>
            </option>
        </c:forEach>
    </select>
    <c:if test="${not empty b.dentystaId}"><span class="blad">${b.dentystaId}</span></c:if>

    <label for="status">Status</label>
    <select id="status" name="status">
        <c:forEach var="s" items="${statusy}">
            <option value="${s}" <c:if test="${p.status == s.name() or (empty p.status and s == 'ZAPLANOWANA')}">selected</c:if>>${s.etykieta}</option>
        </c:forEach>
    </select>
    <c:if test="${not empty b.status}"><span class="blad">${b.status}</span></c:if>

    <div>
        <button type="submit">Zapisz</button>
        <a class="przycisk drugi" href="<c:url value='/wizyty'/>">Anuluj</a>
    </div>
</form>
<%@ include file="/WEB-INF/views/fragmenty/stopka.jspf" %>
