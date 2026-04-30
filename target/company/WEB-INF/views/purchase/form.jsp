<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="fr">
<head>
    <meta charset="UTF-8"/>
    <meta name="viewport" content="width=device-width, initial-scale=1.0"/>
    <title>Company — Nouvel Achat</title>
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
        <a href="${pageContext.request.contextPath}/welcome">Dashboard</a>
        <a href="${pageContext.request.contextPath}/products">Produits</a>
        <a href="${pageContext.request.contextPath}/purchases">Achats</a>
    </div>
    <div class="nav-user">
        <span class="badge-user">${sessionScope.user}</span>
        <a href="${pageContext.request.contextPath}/welcome?action=logout" class="btn-logout">Déconnexion</a>
    </div>
</nav>

<main>
    <div class="form-card">
        <h2>Nouvel achat</h2>
        
        <form id="purchaseForm" method="post" action="${pageContext.request.contextPath}/purchases">
            
            <div class="form-group">
                <label for="productId">Sélectionner le produit</label>
                <select id="productId" name="productId" required>
                    <option value="" disabled selected>-- Choisir un produit --</option>
                    <c:forEach var="p" items="${products}">
                        <option value="${p.id}">${p.name} (Réf: ${p.ref})</option>
                    </c:forEach>
                </select>
            </div>
            
            <div class="form-group">
                <label for="quantity">Quantité achetée</label>
                <input id="quantity" type="number" name="quantity" min="1" placeholder="Ex: 10" required/>
            </div>
            
            <div class="form-group">
                <label for="dateP">Date de l'achat</label>
                <input id="dateP" type="date" name="dateP" required/>
            </div>
            
            <div class="form-actions">
                <button id="btnSavePurchase" type="submit" class="btn-save">Enregistrer l'achat</button>
                <a href="${pageContext.request.contextPath}/purchases" class="btn-cancel">Annuler</a>
            </div>
        </form>
    </div>
</main>

<script>
    // Par défaut, mettre la date du jour
    document.getElementById('dateP').valueAsDate = new Date();
</script>

</body>
</html>
