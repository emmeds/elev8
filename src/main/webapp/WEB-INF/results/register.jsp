<%--
  Created by IntelliJ IDEA.
  User: dista
  Date: 15/06/2025
  Time: 17:02
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>Registrazione - Elev8</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/navcss.css">
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/registerStyle.css">
</head>
<body>
    <%@include file="../navbar.jsp"%>

    <section class="register">
        <%-- Messaggio di errore --%>
        <%
            String errore = (String) request.getAttribute("errore");
            if (errore != null) {
        %>
        <div class="errore"><%= errore %></div>
        <%
            }
        %>

        <form name="registerForm" action="<%=request.getContextPath()%>/registerServlet" method="post" onsubmit="return validateForm()">
            <label for="nome">Nome:</label><br>
            <input type="text" id="nome" name="nome" placeholder="Il tuo nome" required><br>

            <label for="cognome">Cognome:</label><br>
            <input type="text" id="cognome" name="cognome" placeholder="Il tuo cognome" required><br>

            <label for="email">Email:</label><br>
            <input type="email" id="email" name="email" placeholder="La tua email" required><br>

            <label for="password">Password:</label><br>
            <input type="password" id="password" name="password" placeholder="La tua password" required><br>

            <label for="confirmPassword">Conferma password:</label><br>
            <input type="password" id="confirmPassword" name="confirmPassword" placeholder="Conferma la tua password" required><br>

            <label for="indirizzo">Indirizzo:</label><br>
            <input type="text" id="indirizzo" name="indirizzo" placeholder="Dove consegneremo?" required><br>

            <input type="submit" value="Registrati!">
        </form>
    </section>

    <script>
        function validateForm() {
            const password = document.forms["registerForm"]["password"].value;
            const confirmPassword = document.forms["registerForm"]["confirmPassword"].value;

            const strongPasswordRegex = /^(?=.*[A-Z])(?=.*\d)(?=.*[!@#$%^&*()_+\-={}[\]:;"'<>,.?/\\|~`]).{6,}$/;

            if (password !== confirmPassword) {
                alert("Le password non coincidono.");
                return false;
            }

            if (!strongPasswordRegex.test(password)) {
                alert("La password deve contenere almeno 6 caratteri, una lettera maiuscola, un numero e un carattere speciale.");
                return false;
            }

            return true;
        }
    </script>
</body>
</html>
