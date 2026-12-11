<%@ include file="/WEB-INF/views/fragmenty/naglowek.jspf" %>
<%-- param.imie – obiekt predefiniowany EL z parametrami żądania --%>
<h1>Witaj, <c:out value="${empty param.imie ? 'Gościu' : param.imie}"/>!</h1>
<p>Obsłużono żądanie POST.</p>
<p><a href="<c:url value='/start'/>">Wróć (GET)</a></p>
<%@ include file="/WEB-INF/views/fragmenty/stopka.jspf" %>
