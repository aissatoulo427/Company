<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="fr">
<head>
    <meta charset="UTF-8"/>
    <meta name="viewport" content="width=device-width, initial-scale=1.0"/>
    <title>Company - Produits</title>
    <link href="https://fonts.googleapis.com/css2?family=Inter:wght@300;400;600;700&display=swap" rel="stylesheet"/>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css"/>
    <script src="${pageContext.request.contextPath}/js/scripts.js" defer></script>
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
        <a href="${pageContext.request.contextPath}/sales">Ventes</a>
    </div>
    <a href="${pageContext.request.contextPath}/welcome?action=logout" class="btn-logout">Déconnexion</a>
</nav>
<main>
    <div class="page-header">
        <h2>Produits</h2>
        <a id="btnAddProduct" href="${pageContext.request.contextPath}/products?action=form" class="btn-add">Nouveau produit</a>
    </div>
    <table>
        <thead>
            <tr>
                <th>#</th><th>Référence</th><th>Nom</th><th>Stock</th><th>Actions</th>
            </tr>
        </thead>
        <tbody>
            <c:choose>
                <c:when test="${empty products}">
                    <tr><td colspan="5" class="empty">Aucun produit enregistré.</td></tr>
                </c:when>
                <c:otherwise>
                    <c:forEach var="p" items="${products}" varStatus="s">
                        <tr>
                            <td>${s.count}</td>
                            <td><strong>${p.ref}</strong></td>
                            <td>${p.name}</td>
                            <td><span class="badge-stock">${p.stock}</span></td>
                            <td>
                                <a class="action-link edit" href="${pageContext.request.contextPath}/products?action=edit&id=${p.id}">Modifier</a>
                                <a class="action-link del" href="${pageContext.request.contextPath}/products?action=delete&id=${p.id}"
                                   data-confirm="Voulez-vous vraiment supprimer ce produit ? Cette action est irréversible.">Supprimer</a>
                            </td>
                        </tr>
                    </c:forEach>
                </c:otherwise>
            </c:choose>
        </tbody>
    </table>
</main>
</body>
</html>
