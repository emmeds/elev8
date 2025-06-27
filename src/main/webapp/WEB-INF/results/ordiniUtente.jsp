<%--
  Created by IntelliJ IDEA.
  User: dista
  Date: 25/06/2025
  Time: 16:25
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<html>
<head>
    <title>I miei ordini - Elev8</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/navcss.css">
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/ordiniStyle.css">
</head>
<body>
<%@ include file="../navbar.jsp" %>

<div class="ordini-container">
    <h2>I miei ordini</h2>

    <c:choose>
        <c:when test="${not empty ordini}">
            <table>
                <tr>
                    <th>ID Ordine</th>
                    <th>Data</th>
                    <th>Totale</th>
                    <th>Stato</th>
                    <th>Azioni</th>
                </tr>
                <c:forEach var="ordine" items="${ordini}">
                    <tr>
                        <td>${ordine.id}</td>
                        <td>${ordine.dataOrdine}</td>
                        <td>${ordine.totale} €</td>
                        <td>${ordine.stato}</td>
                        <td>
                            <form method="get" action="${pageContext.request.contextPath}/DettaglioOrdine">
                                <input type="hidden" name="idOrdine" value="${ordine.id}" />
                                <button type="submit">Dettagli</button>
                            </form>
                        </td>
                    </tr>
                </c:forEach>
            </table>
        </c:when>
        <c:otherwise>
            <p>Non hai ancora effettuato ordini.</p>
        </c:otherwise>
    </c:choose>
</div>

</body>
</html>
