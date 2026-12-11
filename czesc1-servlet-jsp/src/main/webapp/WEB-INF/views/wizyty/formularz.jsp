<%@ include file="/WEB-INF/views/fragmenty/naglowek.jspf" %>
<%-- ten sam widok służy do dodawania (id puste) i edycji (id ustawione) --%>
<c:choose>
    <c:when test="${empty id}">
        <c:set var="tytul" value="Nowa wizyta"/>
        <c:url var="akcja" value="/wizyty/nowa"/>
        <c:url var="anuluj" value="/wizyty"/>
    </c:when>
    <c:otherwise>
        <c:set var="tytul" value="Edycja wizyty nr ${id}"/>
        <c:url var="akcja" value="/wizyty/edytuj"><c:param name="id" value="${id}"/></c:url>
        <c:url var="anuluj" value="/wizyty/szczegoly"><c:param name="id" value="${id}"/></c:url>
    </c:otherwise>
</c:choose>
<c:set var="p" value="${formularz.pola}"/>
<c:set var="b" value="${formularz.bledy}"/>

<div class="naglowek-strony">
    <div>
        <h1>${tytul}</h1>
        <p class="podtytul">Wszystkie pola są wymagane. Przychodnia przyjmuje w godz. 08:00–19:30.</p>
    </div>
</div>

<div class="karta formularz">
<form method="post" action="${akcja}">
    <c:if test="${not empty b}"><p class="blad-ogolny">Formularz zawiera błędy – popraw zaznaczone pola.</p></c:if>

    <h2>Pacjent</h2>
    <div class="siatka">
        <div class="pole ${not empty b.pacjentImie ? 'z-bledem' : ''}">
            <label for="pacjentImie">Imię</label>
            <input id="pacjentImie" type="text" name="pacjentImie" value="<c:out value='${p.pacjentImie}'/>">
            <c:if test="${not empty b.pacjentImie}"><span class="blad">${b.pacjentImie}</span></c:if>
        </div>
        <div class="pole ${not empty b.pacjentNazwisko ? 'z-bledem' : ''}">
            <label for="pacjentNazwisko">Nazwisko</label>
            <input id="pacjentNazwisko" type="text" name="pacjentNazwisko" value="<c:out value='${p.pacjentNazwisko}'/>">
            <c:if test="${not empty b.pacjentNazwisko}"><span class="blad">${b.pacjentNazwisko}</span></c:if>
        </div>
        <div class="pole ${not empty b.telefon ? 'z-bledem' : ''}">
            <label for="telefon">Telefon (9 cyfr)</label>
            <input id="telefon" type="tel" name="telefon" value="<c:out value='${p.telefon}'/>" placeholder="600100200">
            <c:if test="${not empty b.telefon}"><span class="blad">${b.telefon}</span></c:if>
        </div>
    </div>

    <h2 style="margin-top:1.75rem">Wizyta</h2>
    <div class="siatka">
        <div class="pole ${not empty b.data ? 'z-bledem' : ''}">
            <label for="data">Data</label>
            <input id="data" type="date" name="data" value="<c:out value='${p.data}'/>">
            <c:if test="${not empty b.data}"><span class="blad">${b.data}</span></c:if>
        </div>
        <div class="pole ${not empty b.godzina ? 'z-bledem' : ''}">
            <label for="godzina">Godzina</label>
            <input id="godzina" type="time" name="godzina" value="<c:out value='${p.godzina}'/>">
            <c:if test="${not empty b.godzina}"><span class="blad">${b.godzina}</span></c:if>
        </div>
        <div class="pole szerokie ${not empty b.zabieg ? 'z-bledem' : ''}">
            <label for="zabieg">Zabieg</label>
            <input id="zabieg" type="text" name="zabieg" value="<c:out value='${p.zabieg}'/>" placeholder="np. Przegląd kontrolny">
            <c:if test="${not empty b.zabieg}"><span class="blad">${b.zabieg}</span></c:if>
        </div>
        <div class="pole ${not empty b.dentystaId ? 'z-bledem' : ''}">
            <label for="dentystaId">Dentysta</label>
            <select id="dentystaId" name="dentystaId">
                <option value="">– wybierz –</option>
                <c:forEach var="d" items="${dentysci}">
                    <option value="${d.id}" <c:if test="${p.dentystaId == d.id}">selected</c:if>><c:out value="${d.pelneImie} – ${d.specjalizacja}"/></option>
                </c:forEach>
            </select>
            <c:if test="${not empty b.dentystaId}"><span class="blad">${b.dentystaId}</span></c:if>
        </div>
        <div class="pole ${not empty b.status ? 'z-bledem' : ''}">
            <label for="status">Status</label>
            <select id="status" name="status">
                <c:forEach var="s" items="${statusy}">
                    <option value="${s}" <c:if test="${p.status == s.name() or (empty p.status and s == 'ZAPLANOWANA')}">selected</c:if>>${s.etykieta}</option>
                </c:forEach>
            </select>
            <c:if test="${not empty b.status}"><span class="blad">${b.status}</span></c:if>
        </div>
    </div>

    <div class="przyciski">
        <button type="submit">Zapisz wizytę</button>
        <a class="przycisk drugi" href="${anuluj}">Anuluj</a>
    </div>
</form>
</div>
<%@ include file="/WEB-INF/views/fragmenty/stopka.jspf" %>
