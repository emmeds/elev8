<%--
  Created by IntelliJ IDEA.
  User: dista
  Date: 27/06/2025
  Time: 12:47
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<html>
<head>
    <title>Modifica Profilo</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/navcss.css">
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/modificaProfiloStyle.css">
</head>
<body>
<%@ include file="../navbar.jsp" %>

<div class="form-container">
    <h2>Modifica Profilo</h2>

    <c:if test="${not empty successo}">
        <p id="success" class="success">${successo}</p>
    </c:if>

    <form method="post" action="${pageContext.request.contextPath}/ModificaProfilo">
        <label>Nome:</label>
        <input type="text" name="nome" value="${utente.nome}" required />

        <label>Cognome:</label>
        <input type="text" name="cognome" value="${utente.cognome}" required />

        <label>Indirizzo:</label>
        <input type="text" name="indirizzo" value="${utente.indirizzo}" required />

        <label>Email (non modificabile):</label>
        <input type="email" value="${utente.email}" disabled />

        <label>Nuova Password (opzionale):</label>
        <input type="password" name="password" placeholder="Lascia vuoto per non cambiarla" />

        <button type="submit">Salva modifiche</button>
    </form>
</div>

<script>
    window.addEventListener("DOMContentLoaded", function () {
        const msg = document.getElementById("success");
        if (msg) {
            setTimeout(() => {
                msg.style.display = "none";
            }, 3000);
        }
    });
</script>

</body>
</html>

