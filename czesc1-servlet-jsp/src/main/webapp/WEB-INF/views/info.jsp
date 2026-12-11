<%@ include file="/WEB-INF/views/fragmenty/naglowek.jspf" %>
<div class="naglowek-strony">
    <div>
        <h1>Informacje o aplikacji</h1>
        <p class="podtytul">Servlet <code>/info</code> – odwiedziny tej strony w bieżącej sesji: ${sessionScope.odwiedzinyInfo}</p>
    </div>
</div>
<c:forEach var="grupa" items="${['serwer', 'zadanie', 'aplikacja']}">
    <div class="karta">
        <h2>
            <c:choose>
                <c:when test="${grupa == 'serwer'}">Serwer</c:when>
                <c:when test="${grupa == 'zadanie'}">Żądanie</c:when>
                <c:otherwise>Aplikacja i sesja</c:otherwise>
            </c:choose>
        </h2>
        <dl>
            <c:forEach var="wpis" items="${requestScope[grupa]}">
                <dt><c:out value="${wpis.key}"/></dt>
                <dd><c:out value="${wpis.value}"/></dd>
            </c:forEach>
        </dl>
    </div>
</c:forEach>
<%@ include file="/WEB-INF/views/fragmenty/stopka.jspf" %>
