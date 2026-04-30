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
 * WelcomeServlet — affiche le tableau de bord après connexion.
 * GET /logout → déconnecte l'utilisateur.
 */
public class WelcomeServlet extends HttpServlet {

    private static final Logger log = LoggerFactory.getLogger(WelcomeServlet.class);

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        String action = req.getParameter("action");
        if ("logout".equals(action)) {
            HttpSession session = req.getSession(false);
            if (session != null) {
                String user = (String) session.getAttribute("user");
                session.invalidate();
                log.info("Déconnexion de l'utilisateur : {}", user);
            }
            resp.sendRedirect(req.getContextPath() + "/login");
            return;
        }

        log.debug("Affichage du tableau de bord");
        req.getRequestDispatcher("/WEB-INF/views/welcome.jsp").forward(req, resp);
    }
}
