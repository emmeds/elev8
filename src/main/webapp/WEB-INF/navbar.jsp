<%--
  Created by IntelliJ IDEA.
  User: dista
  Date: 13/05/2025
  Time: 16:15
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!-- navbar.jsp -->
<header>
  <nav class="navbar">
    <div class="navbar-left">
      <img src="./images/logo.png" alt="Logo" class="logo">
      <span class="brand-name">ELEV8</span>
    </div>
    <ul class="navbar-links">
      <li><a href="${pageContext.request.contextPath}/index.jsp">Home</a></li>
      <li><a href="${pageContext.request.contextPath}/Shop">Shop</a></li>
      <li><a href="${pageContext.request.contextPath}/contact.jsp">About</a></li>

      <%
        model.bean.Utente utente = (model.bean.Utente) session.getAttribute("utente");
        if (utente == null) {
      %>
      <li><a href="${pageContext.request.contextPath}/Login">Login</a></li>
      <li><a href="${pageContext.request.contextPath}/register">Registrati</a></li>
      <%
      } else {
      %>
      <li><a href="${pageContext.request.contextPath}/ProfiloUtenteServlet">Profilo (<%= utente.getNome() %>)</a></li>
      <li><a href="${pageContext.request.contextPath}/LogoutServlet">Logout</a></li>
      <% if (utente.isAdmin()) { %>
      <li><a href="${pageContext.request.contextPath}/AdminHome">Admin</a></li>
      <% } %>
      <%
        }
      %>

      <li><a href="${pageContext.request.contextPath}/Wishlist">Wishlist</a></li>
      <li><a href="${pageContext.request.contextPath}/Carrello">Carrello</a></li>
    </ul>
  </nav>
</header>

