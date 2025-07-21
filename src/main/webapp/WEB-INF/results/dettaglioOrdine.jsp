<%--
  Created by IntelliJ IDEA.
  User: dista
  Date: 25/06/2025
  Time: 16:47
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ page import="java.util.List" %>
<%@ page import="model.bean.DettaglioOrdine" %>

<html>
<head>
    <title>Dettagli Ordine - Elev8</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/navcss.css">
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/dettaglioOrdineStyle.css">
</head>
<body>

<%@ include file="../navbar.jsp" %>

<div class="dettaglio-container">
    <h2>Dettagli Ordine #${ordineId}</h2>

    <c:choose>
        <c:when test="${not empty dettagli}">
            <table>
                <thead>
                <tr>
                    <th>Prodotto</th>
                    <th>Prezzo unitario</th>
                    <th>Quantità</th>
                    <th>Subtotale</th>
                </tr>
                </thead>
                <tbody>
                <c:forEach var="item" items="${dettagli}">
                    <tr>
                        <td>${item.prodotto.nome}</td>
                        <td>${item.prezzoUnitario} €</td>
                        <td>${item.quantita}</td>
                        <td>
                            <c:set var="subtotale" value="${item.prezzoUnitario * item.quantita}" />
                                ${subtotale} €
                        </td>
                    </tr>
                </c:forEach>
                </tbody>
            </table>
        </c:when>
        <c:otherwise>
            <p>Nessun dettaglio trovato per questo ordine.</p>
        </c:otherwise>
    </c:choose>

    <div class="back-btn">
        <c:choose>
            <c:when test="${sessionScope.utente.admin}">
                <a class="btn-indietro" href="${pageContext.request.contextPath}/AdminOrdini">⬅ Torna alla gestione ordini</a>
            </c:when>
            <c:otherwise>
                <a class="btn-indietro" href="${pageContext.request.contextPath}/OrdiniUtente">⬅ Torna ai tuoi ordini</a>
            </c:otherwise>
        </c:choose>
    </div>
</div>

</body>
</html>
