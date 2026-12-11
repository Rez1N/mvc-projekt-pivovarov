<%@ include file="/WEB-INF/views/fragmenty/naglowek.jspf" %>
<h1>Wizyta nr ${wizyta.id}</h1>
<dl>
    <dt>Pacjent</dt><dd><c:out value="${wizyta.pacjent}"/></dd>
    <dt>Telefon</dt><dd><c:out value="${wizyta.telefon}"/></dd>
    <dt>Termin</dt><dd>${wizyta.data}, godz. ${wizyta.godzina}</dd>
    <dt>Zabieg</dt><dd><c:out value="${wizyta.zabieg}"/></dd>
    <dt>Status</dt><dd>${wizyta.status.etykieta}</dd>
    <dt>Dentysta</dt>
    <dd>
        <c:url var="dentystaUrl" value="/dentysci"><c:param name="id" value="${wizyta.dentysta.id}"/></c:url>
        <a href="${dentystaUrl}"><c:out value="${wizyta.dentysta.pelneImie}"/></a>
        (gabinet ${wizyta.dentysta.gabinet})
    </dd>
</dl>

<c:url var="edytujUrl" value="/wizyty/edytuj"><c:param name="id" value="${wizyta.id}"/></c:url>
<a class="przycisk" href="${edytujUrl}">Edytuj</a>
<form method="post" action="<c:url value='/wizyty/usun'/>" style="display:inline"
      onsubmit="return confirm('Czy na pewno usunąć tę wizytę?');">
    <input type="hidden" name="id" value="${wizyta.id}">
    <button type="submit" class="przycisk usun">Usuń</button>
</form>
<a class="przycisk drugi" href="<c:url value='/wizyty'/>">Wróć do listy</a>
<%@ include file="/WEB-INF/views/fragmenty/stopka.jspf" %>
