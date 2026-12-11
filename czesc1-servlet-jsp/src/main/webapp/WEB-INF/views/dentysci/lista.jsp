<%@ include file="/WEB-INF/views/fragmenty/naglowek.jspf" %>
<div class="naglowek-strony">
    <div>
        <h1>Dentyści</h1>
        <p class="podtytul">Lekarze przyjmujący w przychodni</p>
    </div>
</div>
<div class="kafelki">
    <c:forEach var="d" items="${dentysci}">
        <c:url var="dentystaUrl" value="/dentysci"><c:param name="id" value="${d.id}"/></c:url>
        <div class="kafelek">
            <div class="osoba">
                <span class="awatar"><c:out value="${d.inicjaly}"/></span>
                <div>
                    <div class="nazwa"><c:out value="${d.pelneImie}"/></div>
                    <div class="opis"><c:out value="${d.specjalizacja}"/></div>
                </div>
            </div>
            <div class="opis">Gabinet ${d.gabinet}</div>
            <a class="przycisk drugi" href="${dentystaUrl}">Terminarz →</a>
        </div>
    </c:forEach>
</div>
<%@ include file="/WEB-INF/views/fragmenty/stopka.jspf" %>
