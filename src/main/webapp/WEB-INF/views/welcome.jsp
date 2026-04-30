<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html lang="fr">
<head>
    <meta charset="UTF-8"/>
    <meta name="viewport" content="width=device-width, initial-scale=1.0"/>
    <title>Company - Tableau de bord</title>
    <link rel="preconnect" href="https://fonts.googleapis.com"/>
    <link href="https://fonts.googleapis.com/css2?family=Inter:wght@300;400;600;700&display=swap" rel="stylesheet"/>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css"/>
</head>
<body>

<nav>
    <a href="${pageContext.request.contextPath}/welcome" class="nav-brand">
        <img src="${pageContext.request.contextPath}/images/logo.png" alt="Logo" class="nav-logo"/>
        <span>Company</span>
    </a>
    <div class="nav-links">
        <a href="${pageContext.request.contextPath}/products">Produits</a>
        <a href="${pageContext.request.contextPath}/purchases">Achats</a>
        <a href="${pageContext.request.contextPath}/sales">Ventes</a>
    </div>
    <div class="nav-user">
        <span class="badge-user">${sessionScope.user}</span>
        <a id="logoutBtn" href="${pageContext.request.contextPath}/welcome?action=logout" class="btn-logout">Déconnexion</a>
    </div>
</nav>

<main>
    <h2>Tableau de bord</h2>
    <p class="subtitle">Bienvenue, <strong>${sessionScope.user}</strong> ! Gérez vos produits, achats et ventes.</p>
    <br>
    <br>

    <div class="cards">
        <a id="cardProducts" href="${pageContext.request.contextPath}/products" class="card products">
            <h3>Produits</h3>
            <p>Gérez votre catalogue produits : ajouter, modifier ou supprimer des articles.</p>
            <div class="card-arrow">Accéder</div>
        </a>
        <a id="cardPurchases" href="${pageContext.request.contextPath}/purchases" class="card purchases">
            <h3>Achats</h3>
            <p>Suivez toutes vos commandes fournisseurs et vos entrées en stock.</p>
            <div class="card-arrow">Accéder</div>
        </a>
        <a id="cardSales" href="${pageContext.request.contextPath}/sales" class="card sales">
            <h3>Ventes</h3>
            <p>Consultez et enregistrez vos ventes clients pour chaque produit.</p>
            <div class="card-arrow">Accéder</div>
        </a>
    </div>
</main>

</body>
</html>
