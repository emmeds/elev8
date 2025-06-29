<%--
  Created by IntelliJ IDEA.
  User: dista
  Date: 29/06/2025
  Time: 23:23
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<html>
<head>
    <title>Gestione Utenti - Admin</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/navcss.css">
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/adminUtentiStyle.css">
</head>
<body>

<%@ include file="../navbar.jsp" %>

<div class="admin-utenti-container">
    <h2>Gestione Utenti</h2>

    <c:choose>
        <c:when test="${not empty utenti}">
            <table>
                <thead>
                <tr>
                    <th>Nome</th>
                    <th>Email</th>
                    <th>Indirizzo</th>
                    <th>Admin</th>
                    <th>Ordini Effettuati</th>
                    <th>Azioni</th>
                </tr>
                </thead>
                <tbody>
                <c:forEach var="utente" items="${utenti}">
                    <tr>
                        <td>${utente.nome} ${utente.cognome}</td>
                        <td>${utente.email}</td>
                        <td>${utente.indirizzo}</td>
                        <td>
                            <c:choose>
                                <c:when test="${utente.admin}">✔</c:when>
                                <c:otherwise>✖</c:otherwise>
                            </c:choose>
                        </td>
                        <td>${utente.numeroOrdini}</td>
                        <td>
                            <form action="${pageContext.request.contextPath}/DisabilitaUtente" method="post" onsubmit="return confirm('Sei sicuro di voler disabilitare questo utente?');">
                                <input type="hidden" name="idUtente" value="${utente.id}" />
                                <button type="submit">Disabilita</button>
                            </form>
                        </td>
                    </tr>
                </c:forEach>
                </tbody>
            </table>
        </c:when>
        <c:otherwise>
            <p>Nessun utente registrato al momento.</p>
        </c:otherwise>
    </c:choose>
</div>

</body>
</html>
