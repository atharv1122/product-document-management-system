package com.atharv.pdms.controller;

import com.atharv.pdms.model.Product;
import com.atharv.pdms.service.ProductService;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.sql.SQLException;

/**
 * Front controller for the app. One URL (/products) handles every screen:
 *   GET  ?action=list (default) -> product table
 *   GET  ?action=new            -> empty form
 *   GET  ?action=edit&id=..     -> form filled with one product
 *   POST action=insert|update|delete
 */
@WebServlet("/products")
public class ProductServlet extends HttpServlet {

    private final ProductService service = new ProductService();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        String action = req.getParameter("action");
        if (action == null) {
            action = "list";
        }
        try {
            switch (action) {
                case "new" -> showForm(req, resp, null, false);
                case "edit" -> {
                    Product p = service.getProductById(Integer.parseInt(req.getParameter("id")));
                    if (p == null) {
                        redirectToList(req, resp, null);
                        return;
                    }
                    showForm(req, resp, p, true);
                }
                default -> {
                    req.setAttribute("products", service.getAllProducts());
                    req.getRequestDispatcher("/WEB-INF/views/product-list.jsp").forward(req, resp);
                }
            }
        } catch (NumberFormatException e) {
            redirectToList(req, resp, null);
        } catch (SQLException e) {
            throw new ServletException("Database error", e);
        }
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        req.setCharacterEncoding("UTF-8");
        String action = req.getParameter("action");
        if (action == null) {
            action = "";
        }
        try {
            switch (action) {
                case "insert" -> save(req, resp, false);
                case "update" -> save(req, resp, true);
                case "delete" -> {
                    service.deleteProduct(Integer.parseInt(req.getParameter("id")));
                    redirectToList(req, resp, "deleted");
                }
                default -> redirectToList(req, resp, null);
            }
        } catch (NumberFormatException e) {
            redirectToList(req, resp, null);
        } catch (SQLException e) {
            throw new ServletException("Database error", e);
        }
    }

    private void save(HttpServletRequest req, HttpServletResponse resp, boolean isUpdate)
            throws ServletException, IOException, SQLException {
        Product p = new Product();
        p.setProductName(value(req, "productName"));
        p.setCategory(value(req, "category"));
        p.setVersion(value(req, "version"));
        try {
            p.setProductId(Integer.parseInt(value(req, "productId")));
            if (isUpdate) {
                service.updateProduct(p);
            } else {
                service.addProduct(p);
            }
            redirectToList(req, resp, isUpdate ? "updated" : "added");
        } catch (NumberFormatException e) {
            req.setAttribute("error", "Product ID must be a whole number.");
            showForm(req, resp, p, isUpdate);
        } catch (IllegalArgumentException e) {
            req.setAttribute("error", e.getMessage());
            showForm(req, resp, p, isUpdate);
        }
    }

    private void showForm(HttpServletRequest req, HttpServletResponse resp, Product p, boolean isEdit)
            throws ServletException, IOException {
        req.setAttribute("product", p);
        req.setAttribute("isEdit", isEdit);
        req.getRequestDispatcher("/WEB-INF/views/product-form.jsp").forward(req, resp);
    }

    private void redirectToList(HttpServletRequest req, HttpServletResponse resp, String msg)
            throws IOException {
        String url = req.getContextPath() + "/products";
        if (msg != null) {
            url += "?msg=" + msg;
        }
        resp.sendRedirect(url);
    }

    private String value(HttpServletRequest req, String name) {
        String v = req.getParameter(name);
        return v == null ? "" : v.trim();
    }
}
