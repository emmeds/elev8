<%--
  Created by IntelliJ IDEA.
  User: dista
  Date: 19/06/2025
  Time: 23:15
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="model.bean.ItemCarrello" %>
<%@ page import="java.util.List" %>
<%@ page import="java.math.BigDecimal" %>
<html>
<head>
    <title>Carrello - Elev8</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/navcss.css">
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/carrelloStyle.css">
</head>
<body>

<%@ include file="../navbar.jsp" %>
<%
    String indirizzoUtente = (utente != null && utente.getIndirizzo() != null) ? utente.getIndirizzo() : "";
%>
<div class="carrello-container">
    <h2>Carrello</h2>

    <table>
        <tr>
            <th>Prodotto</th>
            <th>Quantità</th>
            <th>Prezzo unitario</th>
            <th>Subtotale</th>
            <th>Rimuovi</th>
        </tr>
        <%
            List<ItemCarrello> items = (List<ItemCarrello>) session.getAttribute("carrello");
            BigDecimal totale = BigDecimal.ZERO;
            if (items != null) {
                for (ItemCarrello item : items) {
                    totale = totale.add(item.getSubTotale());
        %>
        <tr>
            <td><%= item.getProdotto().getNome() %></td>
            <td>
                <form action="${pageContext.request.contextPath}/AggiornaQuantitaCarrelloServlet" method="post" style="display: inline;">
                    <input type="hidden" name="id" value="<%= item.getProdotto().getId() %>"/>
                    <input type="hidden" name="azione" value="decr"/>
                    <button class="quantita-btn" type="submit">➖</button>
                </form>
                <%= item.getQuantita() %>
                <form action="${pageContext.request.contextPath}/AggiornaQuantitaCarrelloServlet" method="post" style="display: inline;">
                    <input type="hidden" name="id" value="<%= item.getProdotto().getId() %>"/>
                    <input type="hidden" name="azione" value="incr"/>
                    <button class="quantita-btn" type="submit">➕</button>
                </form>
            </td>
            <td><%= item.getProdotto().getPrezzo() %> €</td>
            <td><%= item.getSubTotale() %> €</td>
            <td>
                <form action="${pageContext.request.contextPath}/RimuoviDalCarrelloServlet" method="post">
                    <input type="hidden" name="id" value="<%= item.getProdotto().getId() %>"/>
                    <button class="rimuovi-btn" type="submit">Rimuovi</button>
                </form>
            </td>
        </tr>
        <%
                }
            }
        %>
        <tr class="totale-row">
            <td colspan="3"><strong>Totale:</strong></td>
            <td><strong><%= totale %> €</strong></td>
        </tr>
    </table>

    <form action="${pageContext.request.contextPath}/CheckoutServlet" method="post" class="checkout-form">
        <label for="indirizzo">Indirizzo di spedizione:</label><br>
        <input class="txt-indirizzo" type="text" id="indirizzo" name="indirizzo" value="<%= indirizzoUtente%>" required><br>

        <label for="carta" >Numero di carta:</label><br>
        <input class="n-carta" type="text" id="carta" name="carta" placeholder="Inserisci il numero carta" required><br>

        <button type="submit" class="checkout-btn">Procedi al pagamento</button>
    </form>
</div>

</body>
</html>
