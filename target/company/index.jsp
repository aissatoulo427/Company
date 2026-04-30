<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html lang="fr">
<head>
    <meta charset="UTF-8"/>
    <meta name="viewport" content="width=device-width, initial-scale=1.0"/>
    <title>Company - Connexion</title>
    <link rel="preconnect" href="https://fonts.googleapis.com"/>
    <link href="https://fonts.googleapis.com/css2?family=Inter:wght@300;400;600;700&display=swap" rel="stylesheet"/>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css"/>
</head>
<body class="login-body">
    <div class="login-card">
        <div class="logo">
            <img src="${pageContext.request.contextPath}/images/logo.png" alt="Logo"/>
            <h1>Company</h1>
            <p>Système de gestion d'entreprise</p>
        </div>

        <% if (request.getAttribute("error") != null) { %>
            <div class="alert-error">${error}</div>
        <% } %>

        <form id="loginForm" method="post" action="${pageContext.request.contextPath}/login">
            <div class="form-group">
                <label for="username">Nom d'utilisateur</label>
                <input id="username" type="text" name="username" placeholder="admin" required autocomplete="username"/>
            </div>
            <div class="form-group">
                <label for="password">Mot de passe</label>
                <input id="password" type="password" name="password" placeholder="••••••••" required autocomplete="current-password"/>
            </div>
            <button id="btnLogin" type="submit" class="btn-login">Se connecter</button>
        </form>
    </div>
</body>
</html>
