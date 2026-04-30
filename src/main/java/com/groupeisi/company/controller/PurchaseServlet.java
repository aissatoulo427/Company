package com.groupeisi.company.controller;

import com.groupeisi.company.dto.ProductDto;
import com.groupeisi.company.dto.PurchasesDto;
import com.groupeisi.company.service.IProductService;
import com.groupeisi.company.service.IPurchasesService;
import com.groupeisi.company.service.ProductService;
import com.groupeisi.company.service.PurchasesService;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.IOException;
import java.time.LocalDate;
import java.util.List;

/**
 * PurchaseServlet — CRUD achats
 * GET  /purchases                        → liste
 * GET  /purchases?action=form            → formulaire ajout
 * GET  /purchases?action=delete&id=X     → suppression
 * POST /purchases                        → ajout
 */
public class PurchaseServlet extends HttpServlet {

    private static final Logger log = LoggerFactory.getLogger(PurchaseServlet.class);
    private IPurchasesService purchasesService;
    private IProductService   productService;

    @Override
    public void init() throws ServletException {
        purchasesService = new PurchasesService();
        productService   = new ProductService();
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        String action = req.getParameter("action");

        if ("form".equals(action)) {
            List<ProductDto> products = productService.findAll();
            req.setAttribute("products", products);
            req.setAttribute("purchase", new PurchasesDto());
            req.getRequestDispatcher("/WEB-INF/views/purchase/form.jsp").forward(req, resp);

        } else if ("delete".equals(action)) {
            Long id = Long.parseLong(req.getParameter("id"));
            purchasesService.delete(id);
            log.info("Achat supprimé depuis servlet id={}", id);
            resp.sendRedirect(req.getContextPath() + "/purchases");

        } else {
            List<PurchasesDto> purchases = purchasesService.findAll();
            req.setAttribute("purchases", purchases);
            req.getRequestDispatcher("/WEB-INF/views/purchase/list.jsp").forward(req, resp);
        }
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        Long      productId = Long.parseLong(req.getParameter("productId"));
        int       quantity  = Integer.parseInt(req.getParameter("quantity"));
        LocalDate dateP     = LocalDate.parse(req.getParameter("dateP"));

        PurchasesDto dto = new PurchasesDto();
        dto.setProductId(productId);
        dto.setQuantity(quantity);
        dto.setDateP(dateP);

        purchasesService.save(dto);
        log.info("Achat créé depuis servlet : produit id={}, qty={}", productId, quantity);
        resp.sendRedirect(req.getContextPath() + "/purchases");
    }
}
