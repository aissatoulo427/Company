package com.groupeisi.company.filter;

import jakarta.servlet.*;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.IOException;

/**
 * Filtre d'authentification : redirige vers /login si l'utilisateur n'est pas connecté.
 */
public class AuthFilter implements Filter {

    private static final Logger log = LoggerFactory.getLogger(AuthFilter.class);

    @Override
    public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain)
            throws IOException, ServletException {

        HttpServletRequest  req  = (HttpServletRequest)  request;
        HttpServletResponse resp = (HttpServletResponse) response;

        HttpSession session = req.getSession(false);
        boolean loggedIn = (session != null && session.getAttribute("user") != null);

        if (loggedIn) {
            log.debug("AuthFilter - Accès autorisé : {}", req.getRequestURI());
            chain.doFilter(request, response);
        } else {
            log.warn("AuthFilter - Accès refusé (non connecté) : {}", req.getRequestURI());
            resp.sendRedirect(req.getContextPath() + "/login");
        }
    }
}
