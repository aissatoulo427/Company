package com.groupeisi.company.controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.IOException;

/**
 * LoginServlet — GET : affiche index.jsp | POST : vérifie les credentials.
 * Credentials codés en dur : admin / admin123
 */
public class LoginServlet extends HttpServlet {

    private static final Logger log = LoggerFactory.getLogger(LoginServlet.class);
    private static final String ADMIN_USER = "admin";
    private static final String ADMIN_PASS = "admin123";

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        // Si déjà connecté → rediriger vers welcome
        HttpSession session = req.getSession(false);
        if (session != null && session.getAttribute("user") != null) {
            resp.sendRedirect(req.getContextPath() + "/welcome");
            return;
        }
        req.getRequestDispatcher("/index.jsp").forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        String username = req.getParameter("username");
        String password = req.getParameter("password");

        log.info("Tentative de connexion pour l'utilisateur : {}", username);

        if (ADMIN_USER.equals(username) && ADMIN_PASS.equals(password)) {
            HttpSession session = req.getSession(true);
            session.setAttribute("user", username);
            log.info("Connexion réussie pour : {}", username);
            resp.sendRedirect(req.getContextPath() + "/welcome");
        } else {
            log.warn("Echec de connexion pour : {}", username);
            req.setAttribute("error", "Identifiants incorrects. Veuillez réessayer.");
            req.getRequestDispatcher("/index.jsp").forward(req, resp);
        }
    }
}
