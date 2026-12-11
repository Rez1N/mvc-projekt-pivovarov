<%@ include file="/WEB-INF/views/fragmenty/naglowek.jspf" %>
<%-- param.imie – obiekt predefiniowany EL z parametrami żądania --%>
<h1>Witaj, ${empty param.imie ? 'Gościu' : param.imie}!</h1>
<p>Obsłużono żądanie POST.</p>
<p><a href="${pageContext.request.contextPath}/start">Wróć (GET)</a></p>
<%@ include file="/WEB-INF/views/fragmenty/stopka.jspf" %>
