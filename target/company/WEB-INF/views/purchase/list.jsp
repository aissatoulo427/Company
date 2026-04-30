<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="fr">
<head>
    <meta charset="UTF-8"/>
    <meta name="viewport" content="width=device-width, initial-scale=1.0"/>
    <title>Company - Achats</title>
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
        <h2>Achats</h2>
        <a id="btnAddPurchase" href="${pageContext.request.contextPath}/purchases?action=form" class="btn-add">Nouvel achat</a>
    </div>
    <table>
        <thead>
            <tr><th>#</th><th>Date</th><th>Produit</th><th>Quantité</th><th>Actions</th></tr>
        </thead>
        <tbody>
            <c:choose>
                <c:when test="${empty purchases}">
                    <tr><td colspan="5" class="empty">Aucun achat enregistré.</td></tr>
                </c:when>
                <c:otherwise>
                    <c:forEach var="p" items="${purchases}" varStatus="s">
                        <tr>
                            <td>${s.count}</td>
                            <td>${p.dateP}</td>
                            <td><strong>${p.productName}</strong></td>
                            <td><span class="badge">${p.quantity}</span></td>
                            <td>
                                <a class="action-link del" href="${pageContext.request.contextPath}/purchases?action=delete&id=${p.id}"
                                   data-confirm="Voulez-vous vraiment supprimer cet achat ?">Supprimer</a>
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
