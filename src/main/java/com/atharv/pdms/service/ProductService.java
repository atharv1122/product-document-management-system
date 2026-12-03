package com.atharv.pdms.service;

import com.atharv.pdms.dao.ProductDAO;
import com.atharv.pdms.model.Product;

import java.sql.SQLException;
import java.util.List;

/** Business rules (validation) sit between the servlet and the DAO. */
public class ProductService {

    private final ProductDAO dao = new ProductDAO();

    public boolean addProduct(Product p) throws SQLException {
        validate(p);
        if (dao.getProductById(p.getProductId()) != null) {
            throw new IllegalArgumentException("Product ID " + p.getProductId() + " already exists.");
        }
        return dao.addProduct(p);
    }

    public List<Product> getAllProducts() throws SQLException {
        return dao.getAllProducts();
    }

    public Product getProductById(int id) throws SQLException {
        return dao.getProductById(id);
    }

    public boolean updateProduct(Product p) throws SQLException {
        validate(p);
        return dao.updateProduct(p);
    }

    public boolean deleteProduct(int id) throws SQLException {
        return dao.deleteProduct(id);
    }

    private void validate(Product p) {
        if (p.getProductId() <= 0) {
            throw new IllegalArgumentException("Product ID must be a positive number.");
        }
        if (isBlank(p.getProductName()) || isBlank(p.getCategory()) || isBlank(p.getVersion())) {
            throw new IllegalArgumentException("Product name, category and version are all required.");
        }
    }

    private boolean isBlank(String s) {
        return s == null || s.isBlank();
    }
}
