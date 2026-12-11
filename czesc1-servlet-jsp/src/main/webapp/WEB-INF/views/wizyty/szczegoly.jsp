<%@ include file="/WEB-INF/views/fragmenty/naglowek.jspf" %>
<h1>Wizyta nr ${wizyta.id}</h1>
<dl>
    <dt>Pacjent</dt><dd>${wizyta.pacjent}</dd>
    <dt>Telefon</dt><dd>${wizyta.telefon}</dd>
    <dt>Termin</dt><dd>${wizyta.data}, godz. ${wizyta.godzina}</dd>
    <dt>Zabieg</dt><dd>${wizyta.zabieg}</dd>
    <dt>Status</dt><dd>${wizyta.status.etykieta}</dd>
    <dt>Dentysta</dt>
    <dd><a href="${pageContext.request.contextPath}/dentysci?id=${wizyta.dentysta.id}">${wizyta.dentysta.pelneImie}</a>
        (gabinet ${wizyta.dentysta.gabinet})</dd>
</dl>
<p><a class="przycisk drugi" href="${pageContext.request.contextPath}/wizyty">Wróć do listy</a></p>
<%@ include file="/WEB-INF/views/fragmenty/stopka.jspf" %>
