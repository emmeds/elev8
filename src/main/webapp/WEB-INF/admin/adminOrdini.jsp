<%--
  Created by IntelliJ IDEA.
  User: dista
  Date: 29/06/2025
  Time: 17:35
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<html>
<head>
  <title>Gestione Ordini - Admin</title>
  <link rel="stylesheet" href="${pageContext.request.contextPath}/css/navcss.css">
  <link rel="stylesheet" href="${pageContext.request.contextPath}/css/adminOrdiniStyle.css">
</head>
<body>

<%@ include file="../navbar.jsp" %>

<div class="admin-ordini-container">
  <h2>Gestione Ordini</h2>

  <form method="get" action="${pageContext.request.contextPath}/AdminOrdini" class="filtro-form">
    <label for="email">Email dell'utente:</label>
    <input id="email" type="text" name="email" placeholder="Email utente" value="${param.email}" />
    <label for="stato">Stato degli ordini:</label>
    <select id="stato" name="stato">
      <option value="">Tutti gli stati</option>
      <option value="In elaborazione" ${param.stato == 'In elaborazione' ? 'selected' : ''}>In elaborazione</option>
      <option value="Spedito" ${param.stato == 'Spedito' ? 'selected' : ''}>Spedito</option>
      <option value="Consegnato" ${param.stato == 'Consegnato' ? 'selected' : ''}>Consegnato</option>
      <option value="Annullato" ${param.stato == 'Annullato' ? 'selected' : ''}>Annullato</option>
    </select>
    <button type="submit">Filtra</button>
  </form>

  <c:choose>
    <c:when test="${not empty ordini}">
      <table>
        <thead>
        <tr>
          <th>ID</th>
          <th>Utente</th>
          <th>Data</th>
          <th>Totale</th>
          <th>Stato</th>
          <th>Indirizzo</th>
          <th>Azioni</th>
        </tr>
        </thead>
        <tbody>
        <c:forEach var="ordine" items="${ordini}">
          <tr>
            <td>${ordine.id}</td>
            <td>${ordine.nomeUtente}</td>
            <td>${ordine.dataOrdine}</td>
            <td>${ordine.totale} €</td>
            <td>${ordine.stato}</td>
            <td>${ordine.indirizzoSpedizione}</td>
            <td>
              <c:if test="${ordine.stato != 'Annullato'}">
              <form action="${pageContext.request.contextPath}/ModificaStatoOrdine" method="post">
                <input type="hidden" name="idOrdine" value="${ordine.id}" />
                <c:set var="selectId" value="statoOrdine_${ordine.id}"/>
                <label for="${selectId}">Stato:</label>
                <select id="${selectId}" name="stato">
                  <option value="In elaborazione" ${ordine.stato == 'In elaborazione' ? 'selected' : ''}>In elaborazione</option>
                  <option value="Spedito" ${ordine.stato == 'Spedito' ? 'selected' : ''}>Spedito</option>
                  <option value="Consegnato" ${ordine.stato == 'Consegnato' ? 'selected' : ''}>Consegnato</option>
                  <option value="Annullato" ${ordine.stato == 'Annullato' ? 'selected' : ''}>Annullato</option>
                </select>
                <button type="submit">Aggiorna</button>
              </form>
              </c:if>
              <form method="get" action="${pageContext.request.contextPath}/DettaglioOrdine" style="display:inline;">
                <input type="hidden" name="idOrdine" value="${ordine.id}" />
                <button type="submit">Dettagli</button>
              </form>
            </td>
          </tr>
        </c:forEach>
        </tbody>
      </table>
    </c:when>
    <c:otherwise>
      <p>Nessun ordine presente al momento.</p>
    </c:otherwise>
  </c:choose>
</div>

</body>
</html>
