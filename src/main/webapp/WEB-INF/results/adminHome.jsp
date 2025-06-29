<%--
  Created by IntelliJ IDEA.
  User: dista
  Date: 27/06/2025
  Time: 14:17
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@include file="../navbar.jsp"%>
<html>
<head>
    <title>Dashboard Admin - Elev8</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/navcss.css">
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/adminHomeStyle.css">
</head>
<body>
    <div class="admin-container">
        <h1>Benvenuto nella Dashboard Admin</h1>

        <div class="admin-actions">
            <a href="${pageContext.request.contextPath}/AdminProdotti" class="admin-btn">Gestione Prodotti</a>
            <a href="${pageContext.request.contextPath}/AdminOrdini" class="admin-btn">Gestione Ordini</a>
            <a href="${pageContext.request.contextPath}/AdminUtenti" class="admin-btn">Gestisci Utenti</a>
            <a href="${pageContext.request.contextPath}/Shop" class="admin-btn">Torna al sito</a>
        </div>
    </div>
</body>
</html>
