<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="fr">
<head>
    <meta charset="UTF-8"/>
    <meta name="viewport" content="width=device-width, initial-scale=1.0"/>
    <title>Company — <c:choose><c:when test="${not empty product.id}">Modifier</c:when><c:otherwise>Nouveau</c:otherwise></c:choose> Produit</title>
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
    </div>
    <div class="nav-user">
        <span class="badge-user">${sessionScope.user}</span>
        <a href="${pageContext.request.contextPath}/welcome?action=logout" class="btn-logout">Déconnexion</a>
    </div>
</nav>

<main>
    <div class="form-card">
        <h2>
            <c:choose>
                <c:when test="${not empty product.id}">Modifier le produit</c:when>
                <c:otherwise>Nouveau produit</c:otherwise>
            </c:choose>
        </h2>
        
        <form id="productForm" method="post" action="${pageContext.request.contextPath}/products">
            <input type="hidden" name="id" value="${product.id}"/>
            
            <div class="form-group">
                <label for="ref">Référence</label>
                <input id="ref" type="text" name="ref" value="${product.ref}" placeholder="Ex: REF-100" required/>
            </div>
            
            <div class="form-group">
                <label for="name">Nom du produit</label>
                <input id="name" type="text" name="name" value="${product.name}" placeholder="Ex: Ordinateur Dell" required/>
            </div>
            
            <div class="form-group">
                <label for="stock">Stock initial</label>
                <input id="stock" type="number" name="stock" value="${product.stock}" min="0" placeholder="0" required/>
            </div>
            
            <div class="form-actions">
                <button id="btnSaveProduct" type="submit" class="btn-save">Enregistrer</button>
                <a href="${pageContext.request.contextPath}/products" class="btn-cancel">Annuler</a>
            </div>
        </form>
    </div>
</main>

</body>
</html>
