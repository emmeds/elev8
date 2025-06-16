<%--
  Created by IntelliJ IDEA.
  User: dista
  Date: 13/05/2025
  Time: 16:12
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>



<html>
<head>
    <title>Elev8</title>
    <link rel="icon" type="image/x-icon" href="images/favicon.ico">
    <link rel="stylesheet" href="css/navcss.css">
    <link rel="stylesheet" href="css/indexStyle.css">
</head>
<body>
    <%@include file="WEB-INF/navbar.jsp"%>


    <div class="carousel-container">
        <div class="carousel-track">
            <img src="images/logoNike.jpg" alt="Nike">
            <img src="images/logoAdidas.jpg" alt="Adidas">
            <img src="images/logoOcto.jpg" alt="Octopus">
            <img src="images/logoPuma.jpg" alt="Champion">
            <img src="images/logoNike.jpg" alt="Nike">
            <img src="images/logoAdidas.jpg" alt="Adidas">
            <img src="images/logoOcto.jpg" alt="Octopus">
            <img src="images/logoPuma.jpg" alt="Champion">
        </div>
    </div>

    <section class="intro-section">
        <h2>Benvenuto su Elev8</h2>
        <a target="_self" href="${pageContext.request.contextPath}/register">Clicca per reggistrati!</a>
        <p>
            Elev8 nasce per portare in alto il tuo stile. La nostra missione è selezionare il meglio dello streetwear internazionale e offrirlo in un’unica piattaforma dedicata a chi vive la moda come espressione personale.
            <br><br>
            Collaboriamo con brand iconici e realtà emergenti per garantirti capi autentici, originali e di qualità. Dalla felpa oversize al pantalone tecnico, ogni prodotto è scelto per aiutarti a distinguerti.
            <br><br>
            Non siamo solo un e-commerce. Siamo una community che respira creatività, identità e cultura urbana. Scopri le collezioni e fai evolvere il tuo modo di vestire con Elev8.
        </p>
    </section>

</body>
</html>
