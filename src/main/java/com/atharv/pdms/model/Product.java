package com.atharv.pdms.model;

public class Product {
    private int productId;
    private String productName;
    private String category;
    private String version;

    public Product() {}

    public Product(int productId, String productName, String category, String version) {
        this.productId = productId;
        this.productName = productName;
        this.category = category;
        this.version = version;
    }

    public int getProductId() { return productId; }
    public void setProductId(int productId) { this.productId = productId; }

    public String getProductName() { return productName; }
    public void setProductName(String productName) { this.productName = productName; }

    public String getCategory() { return category; }
    public void setCategory(String category) { this.category = category; }

    public String getVersion() { return version; }
    public void setVersion(String version) { this.version = version; }

    @Override
    public String toString() {
        return productId + " | " + productName + " | " + category + " | " + version;
    }
}
