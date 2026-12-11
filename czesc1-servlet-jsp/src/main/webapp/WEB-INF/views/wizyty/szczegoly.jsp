<%@ include file="/WEB-INF/views/fragmenty/naglowek.jspf" %>
<div class="naglowek-strony">
    <div>
        <h1>Wizyta nr ${wizyta.id}</h1>
        <p class="podtytul">${wizyta.dataTekst}, godz. ${wizyta.godzina}</p>
    </div>
    <c:set var="s" value="${wizyta.status}"/><%@ include file="/WEB-INF/views/fragmenty/status.jspf" %>
</div>
<div class="karta">
    <dl>
        <dt>Pacjent</dt><dd><c:out value="${wizyta.pacjent}"/></dd>
        <dt>Telefon</dt><dd><c:out value="${wizyta.telefon}"/></dd>
        <dt>Termin</dt><dd>${wizyta.dataTekst}, godz. ${wizyta.godzina}</dd>
        <dt>Zabieg</dt><dd><c:out value="${wizyta.zabieg}"/></dd>
        <dt>Dentysta</dt>
        <dd>
            <c:url var="dentystaUrl" value="/dentysci"><c:param name="id" value="${wizyta.dentysta.id}"/></c:url>
            <a href="${dentystaUrl}"><c:out value="${wizyta.dentysta.pelneImie}"/></a>
            <span class="male">· gabinet ${wizyta.dentysta.gabinet}</span>
        </dd>
    </dl>
    <div class="przyciski">
        <c:url var="edytujUrl" value="/wizyty/edytuj"><c:param name="id" value="${wizyta.id}"/></c:url>
        <a class="przycisk" href="${edytujUrl}">Edytuj</a>
        <form method="post" action="<c:url value='/wizyty/usun'/>"
              onsubmit="return confirm('Czy na pewno usunąć tę wizytę?');">
            <input type="hidden" name="id" value="${wizyta.id}">
            <button type="submit" class="przycisk usun">Usuń</button>
        </form>
        <a class="przycisk drugi" href="<c:url value='/wizyty'/>">← Wróć do listy</a>
    </div>
</div>
<%@ include file="/WEB-INF/views/fragmenty/stopka.jspf" %>
