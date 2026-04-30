<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="fr">
<head>
    <meta charset="UTF-8"/>
    <meta name="viewport" content="width=device-width, initial-scale=1.0"/>
    <title>Company - Ventes</title>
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
        <h2>Ventes</h2>
        <a id="btnAddSale" href="${pageContext.request.contextPath}/sales?action=form" class="btn-add">Nouvelle vente</a>
    </div>
    <table>
        <thead>
            <tr><th>#</th><th>Date</th><th>Produit</th><th>Quantité</th><th>Actions</th></tr>
        </thead>
        <tbody>
            <c:choose>
                <c:when test="${empty sales}">
                    <tr><td colspan="5" class="empty">Aucune vente enregistrée.</td></tr>
                </c:when>
                <c:otherwise>
                    <c:forEach var="s" items="${sales}" varStatus="st">
                        <tr>
                            <td>${st.count}</td>
                            <td>${s.dateS}</td>
                            <td><strong>${s.productName}</strong></td>
                            <td><span class="badge">${s.quantity}</span></td>
                            <td>
                                <a class="action-link del" href="${pageContext.request.contextPath}/sales?action=delete&id=${s.id}"
                                   data-confirm="Voulez-vous vraiment supprimer cette vente ?">Supprimer</a>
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
