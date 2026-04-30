package com.groupeisi.company.controller;

import com.groupeisi.company.dto.ProductDto;
import com.groupeisi.company.service.IProductService;
import com.groupeisi.company.service.ProductService;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.IOException;
import java.util.List;

/**
 * ProductServlet — CRUD produits
 * GET  /products          → liste
 * GET  /products?action=form           → formulaire ajout
 * GET  /products?action=edit&id=X      → formulaire modification
 * GET  /products?action=delete&id=X    → suppression
 * POST /products                       → ajout/modification
 */
public class ProductServlet extends HttpServlet {

    private static final Logger log = LoggerFactory.getLogger(ProductServlet.class);
    private IProductService productService;

    @Override
    public void init() throws ServletException {
        productService = new ProductService();
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        String action = req.getParameter("action");

        if ("form".equals(action)) {
            // Nouveau produit
            req.setAttribute("product", new ProductDto());
            req.getRequestDispatcher("/WEB-INF/views/product/form.jsp").forward(req, resp);

        } else if ("edit".equals(action)) {
            Long id = Long.parseLong(req.getParameter("id"));
            ProductDto dto = productService.findById(id)
                    .orElseThrow(() -> new ServletException("Produit introuvable id=" + id));
            req.setAttribute("product", dto);
            req.getRequestDispatcher("/WEB-INF/views/product/form.jsp").forward(req, resp);

        } else if ("delete".equals(action)) {
            Long id = Long.parseLong(req.getParameter("id"));
            productService.delete(id);
            log.info("Produit supprimé depuis servlet id={}", id);
            resp.sendRedirect(req.getContextPath() + "/products");

        } else {
            // Liste
            List<ProductDto> products = productService.findAll();
            req.setAttribute("products", products);
            req.getRequestDispatcher("/WEB-INF/views/product/list.jsp").forward(req, resp);
        }
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        String idStr = req.getParameter("id");
        String ref   = req.getParameter("ref");
        String name  = req.getParameter("name");
        int stock    = Integer.parseInt(req.getParameter("stock"));

        ProductDto dto = new ProductDto();
        dto.setRef(ref);
        dto.setName(name);
        dto.setStock(stock);

        if (idStr != null && !idStr.isBlank()) {
            dto.setId(Long.parseLong(idStr));
            productService.update(dto);
            log.info("Produit mis à jour depuis servlet : {}", dto.getRef());
        } else {
            productService.save(dto);
            log.info("Produit créé depuis servlet : {}", dto.getRef());
        }

        resp.sendRedirect(req.getContextPath() + "/products");
    }
}
