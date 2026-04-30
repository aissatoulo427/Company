package com.groupeisi.company.controller;

import com.groupeisi.company.dto.ProductDto;
import com.groupeisi.company.dto.SalesDto;
import com.groupeisi.company.service.IProductService;
import com.groupeisi.company.service.ISalesService;
import com.groupeisi.company.service.ProductService;
import com.groupeisi.company.service.SalesService;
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
 * SaleServlet — CRUD ventes
 * GET  /sales                        → liste
 * GET  /sales?action=form            → formulaire ajout
 * GET  /sales?action=delete&id=X     → suppression
 * POST /sales                        → ajout
 */
public class SaleServlet extends HttpServlet {

    private static final Logger log = LoggerFactory.getLogger(SaleServlet.class);
    private ISalesService   salesService;
    private IProductService productService;

    @Override
    public void init() throws ServletException {
        salesService   = new SalesService();
        productService = new ProductService();
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        String action = req.getParameter("action");

        if ("form".equals(action)) {
            List<ProductDto> products = productService.findAll();
            req.setAttribute("products", products);
            req.setAttribute("sale", new SalesDto());
            req.getRequestDispatcher("/WEB-INF/views/sale/form.jsp").forward(req, resp);

        } else if ("delete".equals(action)) {
            Long id = Long.parseLong(req.getParameter("id"));
            salesService.delete(id);
            log.info("Vente supprimée depuis servlet id={}", id);
            resp.sendRedirect(req.getContextPath() + "/sales");

        } else {
            List<SalesDto> sales = salesService.findAll();
            req.setAttribute("sales", sales);
            req.getRequestDispatcher("/WEB-INF/views/sale/list.jsp").forward(req, resp);
        }
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        Long      productId = Long.parseLong(req.getParameter("productId"));
        int       quantity  = Integer.parseInt(req.getParameter("quantity"));
        LocalDate dateS     = LocalDate.parse(req.getParameter("dateS"));
        
        SalesDto dto = new SalesDto();
        dto.setProductId(productId);
        dto.setQuantity(quantity);
        dto.setDateS(dateS);

        salesService.save(dto);
        log.info("Vente créée depuis servlet : produit id={}, qty={}", productId, quantity);
        resp.sendRedirect(req.getContextPath() + "/sales");
    }
}
