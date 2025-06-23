<%--
  Created by IntelliJ IDEA.
  User: dista
  Date: 23/06/2025
  Time: 17:12
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ include file="../navbar.jsp" %>
<html>
<head>
  <title>Ordine Confermato - Elev8</title>
  <link rel="stylesheet" href="${pageContext.request.contextPath}/css/navcss.css">
  <link rel="stylesheet" href="${pageContext.request.contextPath}/css/confermaOrdineStyle.css">
</head>
<body>
  <div class="conferma-container">
    <h1>Ordine confermato!</h1>
    <p>Grazie per il tuo acquisto. Riceverai una conferma via email a breve.</p>

    <form action="${pageContext.request.contextPath}/Shop">
      <button type="submit">Torna allo shopping</button>
    </form>
  </div>
</body>
</html>
