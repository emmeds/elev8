<%--
  Created by IntelliJ IDEA.
  User: dista
  Date: 16/06/2025
  Time: 19:42
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>Login - Elev8</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/navcss.css">
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/loginStyle.css">
</head>
<body>
<%@include file="../navbar.jsp"%>

<section class="login">

    <% String erroreLogin = (String) request.getAttribute("erroreLogin"); %>
    <% if (erroreLogin != null) { %>
    <p style="color:red;"><%= erroreLogin %></p>
    <% } %>

    <form name="loginForm" action="<%=request.getContextPath()%>/LoginServlet" method="post" onsubmit="return validateForm()">
        <label for="email">Email:</label><br>
        <input type="email" id="email" name="email" placeholder="La tua email" required><br>

        <label for="password">Password:</label><br>
        <input type="password" id="password" name="password" placeholder="La tua password" required><br>

        <input type="submit" value="Accedi!">
    </form>
</section>

<script>
    function validateForm() {
        const email = document.forms["loginForm"]["email"].value.trim();
        const password = document.forms["loginForm"]["password"].value.trim();

        // Regex: qualunque testo + @ + qualunque dominio + . + estensione
        const emailRegex = /^[a-zA-Z0-9._%+-]+@[a-zA-Z0-9.-]+\.[a-zA-Z]{2,}$/;

        if (email === "" || password === "") {
            alert("Tutti i campi devono essere compilati.");
            return false;
        }

        if (!emailRegex.test(email)) {
            alert("Inserisci un'email valida. Es: esempio@gmail.com");
            return false;
        }

        return true;
    }
</script>
</body>
</html>

