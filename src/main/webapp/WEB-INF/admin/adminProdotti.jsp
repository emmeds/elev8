<%--
  Created by IntelliJ IDEA.
  User: dista
  Date: 27/06/2025
  Time: 14:45
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<html>
<head>
    <title>Gestione Prodotti - Admin</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/navcss.css">
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/adminStyle.css">
</head>
<body>

<%@ include file="../navbar.jsp" %>

<div class="admin-container">
    <h2>Gestione Prodotti</h2>

    <a href="${pageContext.request.contextPath}/MostraAggiungiProdotto" class="btn-aggiungi">➕ Aggiungi Nuovo Prodotto</a>
    <table>
        <thead>
        <tr>
            <th>ID</th>
            <th>Immagine</th>
            <th>Nome</th>
            <th>Prezzo</th>
            <th>Quantità</th>
            <th>Categoria</th>
            <th>Azioni</th>
        </tr>
        </thead>
        <tbody>
        <c:forEach var="prodotto" items="${prodotti}">
            <tr>
                <td>${prodotto.id}</td>
                <td>
                    <img src="${pageContext.request.contextPath}/images/${prodotto.immagine_url}"
                         alt="${prodotto.nome}" class="admin-img">
                </td>
                <td>${prodotto.nome}</td>
                <td>${prodotto.prezzo} €</td>
                <td>${prodotto.quantitaDisponibile}</td>
                <td>${prodotto.categoriaId}</td>
                <td>
                    <form action="${pageContext.request.contextPath}/AdminModificaProdotto" method="get" style="display:inline;">
                        <input type="hidden" name="id" value="${prodotto.id}">
                        <button type="submit" class="btn-modifica">Modifica</button>
                    </form>
                    <form action="${pageContext.request.contextPath}/AdminEliminaProdottoServlet" method="post" style="display:inline;">
                        <input type="hidden" name="id" value="${prodotto.id}">
                        <button type="submit" class="btn-elimina">Elimina</button>
                    </form>
                </td>
            </tr>
        </c:forEach>
        </tbody>
    </table>
</div>

</body>
</html>
