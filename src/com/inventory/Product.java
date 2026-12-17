package com.inventory;


import java.io.Serializable;
class Product implements Serializable {
    static final long serialVersionUID = 1L;
    int productId;
    String productName;
    String category;
    double price;
    int quantity;
    String supplierName;
    Product(int productId, String productName, String category,double price, int quantity, String supplierName) {
        this.productId = productId;
        this.productName = productName;
        this.category = category;
        this.price = price;
        this.quantity = quantity;
        this.supplierName = supplierName;
    }
    void displayProduct() {
        System.out.println("-------------------------------");
        System.out.println("Product ID    : " + productId);
        System.out.println("Product Name  : " + productName);
        System.out.println("Category      : " + category);
        System.out.println("Price         : " + price);
        System.out.println("Quantity      : " + quantity);
        System.out.println("Supplier Name : " + supplierName);
        System.out.println("-------------------------------");
    }
}
