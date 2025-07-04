
<%--
  Created by IntelliJ IDEA.
  User: dista
  Date: 28/06/2025
  Time: 16:14
  To change this template use File | Settings | File Templates.
--%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ page contentType="text/html;charset=UTF-8" language="java"%>
<html>
<head>
    <title>Modifica prodotti - Admin</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/navcss.css">
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/modificaProdottiStyle.css">
</head>
<body>
<%@include file="../navbar.jsp"%>
<h2>Modifica Prodotto</h2>
<c:if test="${not empty errore}">
    <p class="error">${errore}</p>
</c:if>
<form action="${pageContext.request.contextPath}/AdminModificaProdotto" method="post">
    <input type="hidden" name="id" value="${prodotto.id}" />
    <label for="nome">Nome:</label>
    <input name="nome" id="nome" value="${prodotto.nome}" required /><br>
    <label for="descrizione">Descrizione:</label>
    <textarea id="descrizione" name="descrizione">${prodotto.descrizione}</textarea><br>
    <label for="prezzo">Prezzo (€):</label>
    <input id="prezzo" name="prezzo" value="${prodotto.prezzo}" required /><br>
    <label for="quantita">Quantit&#224; disp:</label>
    <input id="quantita" name="quantita" value="${prodotto.quantitaDisponibile}" required /><br>
    <label for="categoriaid">Categoria:</label>
    <input id="categoriaid" name="categoriaId" value="${prodotto.categoriaId}" required /><br>
    <label for="immaine_url">Immagine URL:</label>
    <input id="immaine_url" name="immagine_url" value="${prodotto.immagine_url}" /><br>
    <button type="submit">Salva modiche</button>
    <a href="${pageContext.request.contextPath}/AdminHome">Annulla</a>
</form>
</body>
</html>
