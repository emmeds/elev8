<%--
  Created by IntelliJ IDEA.
  User: dista
  Date: 25/06/2025
  Time: 15:45
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="model.bean.Utente" %>
<%@ include file="../navbar.jsp" %>
<html>
<head>
    <title>Profilo Utente - Elev8</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/navcss.css">
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/profiloStyle.css">
</head>
<body>
<%

    if (utente == null) {
        response.sendRedirect(request.getContextPath() + "/Login");
        return;
    }
%>

<div class="profilo-container">
    <div class="sidebar">
        <ul>
            <li><a href="${pageContext.request.contextPath}/OrdiniUtente">I miei ordini</a></li>
            <li><a href="${pageContext.request.contextPath}/ModificaProfilo">Modifica profilo</a></li>
            <li><a href="${pageContext.request.contextPath}/EliminaProfilo">Elimina profilo</a></li>
        </ul>
    </div>

    <div class="profilo-content">
        <h2>Benvenuto, <%= utente.getNome() %>!</h2>
        <p><strong>Nome:</strong> <%= utente.getNome() %></p>
        <p><strong>Cognome:</strong> <%= utente.getCognome() %></p>
        <p><strong>Email:</strong> <%= utente.getEmail() %></p>
        <p><strong>Indirizzo di spedizione:</strong> <%= utente.getIndirizzo() %></p>
    </div>
</div>

</body>
</html>
