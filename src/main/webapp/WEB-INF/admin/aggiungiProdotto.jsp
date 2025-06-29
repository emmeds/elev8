<%--
  Created by IntelliJ IDEA.
  User: dista
  Date: 29/06/2025
  Time: 12:13
  To change this template use File | Settings | File Templates.
--%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
  <title>Aggiungi Nuovo Prodotto - Admin</title>
  <link rel="stylesheet" href="${pageContext.request.contextPath}/css/navcss.css">
  <link rel="stylesheet" href="${pageContext.request.contextPath}/css/aggiungiProdottoStyle.css">
</head>
<body>
<%@ include file="../navbar.jsp" %>

<div class="form-container">
  <h2>Aggiungi Prodotto</h2>

  <c:if test="${not empty errore}">
    <p class="error">${errore}</p>
  </c:if>
  <c:if test="${not empty successo}">
    <p class="success">${successo}</p>
  </c:if>

  <form action="${pageContext.request.contextPath}/AggiungiProdotto" method="post">
    <label for="nome">Nome:</label>
    <input type="text" name="nome" id="nome" required>

    <label for="descrizione">Descrizione:</label>
    <textarea name="descrizione" id="descrizione" rows="4"></textarea>

    <label for="prezzo">Prezzo (€):</label>
    <input type="number" name="prezzo" id="prezzo" step="0.01" required>

    <label for="quantita">Quantità disponibile:</label>
    <input type="number" name="quantita" id="quantita" required>

    <label for="sesso">Sesso:</label>
    <select name="sesso" id="sesso">
      <option value="Uomo">Uomo</option>
      <option value="Donna">Donna</option>
      <option value="Unisex">Unisex</option>
    </select>

    <label for="categoriaId">ID Categoria:</label>
    <input type="number" name="categoriaId" id="categoriaId" required>

    <label for="immagine_url">URL immagine:</label>
    <input type="text" name="immagine_url" id="immagine_url">

    <button type="submit">Aggiungi</button>
    <a href="${pageContext.request.contextPath}/AdminProdotti">Annulla</a>
  </form>
</div>
</body>
</html>
