<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%--
  Created by IntelliJ IDEA.
  User: dista
  Date: 16/06/2025
  Time: 23:36
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="java.util.*, model.bean.Prodotto" %>
<html>
<head>
    <title>Shop - Elev8</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/navcss.css">
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/shopStyle.css">
</head>
<body>
<%@include file="../navbar.jsp"%>

<section class="shop">
    <h2>Prodotti disponibili</h2>

    <div class="category-filter">
        <form method="get" action="${pageContext.request.contextPath}/Shop">
            <button type="submit">Tutti</button>
        </form>
        <c:forEach var="cat" items="${categorie}">
            <form method="get" action="${pageContext.request.contextPath}/Shop" style="display: inline;">
                <input type="hidden" name="categoria" value="${cat.id}" />
                <button type="submit">${cat.nome}</button>
            </form>
        </c:forEach>
    </div>

    <div class="product-list">
        <%
            List<Prodotto> prodotti = (List<Prodotto>) request.getAttribute("prodotti");
            if (prodotti != null) {
                for (Prodotto p : prodotti) {
        %>
        <div class="product-card">
            <img src="${pageContext.request.contextPath}/images/<%=p.getImmagine_url()%>" alt="<%= p.getNome() %>">


            <h3><%= p.getNome() %></h3>
            <p><%= p.getDescrizione() %></p>
            <strong><%= p.getPrezzo() %> €</strong>

            <form action="${pageContext.request.contextPath}/AggiungiAlCarrelloServlet" method="post">
                <input type="hidden" name="id" value="<%= p.getId() %>" />
                <button type="submit" class="btn-carrello">Aggiungi al carrello</button>
            </form>
        </div>
        <%
            }
        } else {
        %>
        <p>Nessun prodotto trovato.</p>
        <%
            }
        %>
    </div>
</section>

</body>
</html>

