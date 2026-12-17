package com.inventory;

import java.util.HashMap;
import java.util.Scanner;
import java.io.IOException;

class InventoryServiceImpl implements InventoryService {
    Scanner sc;
    HashMap<Integer, Product> products = new HashMap<>();
    @SuppressWarnings("unchecked")
    InventoryServiceImpl(Scanner sc)
            throws IOException, ClassNotFoundException {
        this.sc = sc;
        Object data = FileManager.loadData();
        if(data != null) {
            products = (HashMap<Integer, Product>) data;
        }
    }
    void saveData() {
        try {
            FileManager.saveData(products);
            System.out.println("Data Saved Successfully");
        }
        catch(IOException e) {
            System.out.println("Unable to Save Data");
        }
    }
    public void addProduct() {
        System.out.println("Enter Product ID");
        int id = Integer.parseInt(sc.nextLine());
        if(id <= 0 || products.containsKey(id)) {
            System.out.println("Invalid or Duplicate Product ID");
            return;
        }
        System.out.println("Enter Product Name");
        String name = sc.nextLine();
        System.out.println("Enter Product Category");
        String category = sc.nextLine();
        System.out.println("Enter Product Price");
        double price = Double.parseDouble(sc.nextLine());
        System.out.println("Enter Product Quantity");
        int quantity = Integer.parseInt(sc.nextLine());
        System.out.println("Enter Supplier Name");
        String supplier = sc.nextLine();
        if(name.isBlank() || category.isBlank()
                || supplier.isBlank() || price <= 0
                || !Double.isFinite(price) || quantity < 0) {
            System.out.println("Invalid Product Details");
            return;
        }
        Product product = new Product(
                id, name, category, price, quantity, supplier);
        products.put(id, product);
        System.out.println("Product Added Successfully");
        saveData();
    }
    Product findProduct() throws ProductNotFoundException {
        System.out.println("Enter Product ID");
        int id = Integer.parseInt(sc.nextLine());
        Product product = products.get(id);
        if(product == null) {
            throw new ProductNotFoundException( "Product Not Found");
        }
        return product;
    }
    public void searchProduct()  throws ProductNotFoundException {
        Product product = findProduct();
        product.displayProduct();
    }
    public void updateProduct() throws ProductNotFoundException {
        Product product = findProduct();
        System.out.println("Enter New Product Name");
        String name = sc.nextLine();
        System.out.println("Enter New Category");
        String category = sc.nextLine();
        System.out.println("Enter New Price");
        double price = Double.parseDouble(sc.nextLine());
        System.out.println("Enter New Supplier Name");
        String supplier = sc.nextLine();
        if(name.isBlank() || category.isBlank()
                || supplier.isBlank() || price <= 0
                || !Double.isFinite(price)) {
            System.out.println("Invalid Product Details");
            return;
        }
        product.productName = name;
        product.category = category;
        product.price = price;
        product.supplierName = supplier;
        System.out.println("Product Updated Successfully");
        saveData();
    }
    public void deleteProduct()  throws ProductNotFoundException {
        Product product = findProduct();
        products.remove(product.productId);
        System.out.println("Product Deleted Successfully");
        saveData();
    }
    public void displayAllProducts() {
        if(products.isEmpty()) {
            System.out.println("No Products Available");
            return;
        }
        for(Product product : products.values()) {
            product.displayProduct();
        }
        System.out.println("Total Products : " + products.size());
    }
    public void addStock() throws ProductNotFoundException {
        Product product = findProduct();
        System.out.println("Enter Stock Quantity");
        int quantity = Integer.parseInt(sc.nextLine());
        if(quantity <= 0
                || quantity > Integer.MAX_VALUE - product.quantity) {
            System.out.println("Invalid Quantity");
            return;
        }
        product.quantity = product.quantity + quantity;
        System.out.println("Stock Added Successfully");
        System.out.println("Available Stock : " + product.quantity);
        saveData();
    }
    public void sellProduct() throws ProductNotFoundException, InsufficientStockException {
        Product product = findProduct();
        System.out.println("Enter Selling Quantity");
        int quantity = Integer.parseInt(sc.nextLine());
        if(quantity <= 0) {
            System.out.println("Invalid Quantity");
            return;
        }
        if(quantity > product.quantity) {
        	throw new InsufficientStockException("Insufficient Stock Available");
        }
        double total = product.price * quantity;
        if(!Double.isFinite(total)) {
            System.out.println("Invalid Total Amount");
            return;
        }
        product.quantity = product.quantity - quantity;
        System.out.println("==============================");
        System.out.println("         PRODUCT BILL");
        System.out.println("==============================");
        System.out.println("Product Name : " + product.productName);
        System.out.println("Price        : " + product.price);
        System.out.println("Quantity     : " + quantity);
        System.out.printf("Total Amount : %.2f%n", total);
        System.out.println("==============================");
        System.out.println("Product Sold Successfully");
        System.out.println("Remaining Stock : " + product.quantity);
        if(product.quantity <= 5) {
            System.out.println("Warning : Low Stock");
        }
        saveData();
    }
    public void lowStockAlert() {
        boolean found = false;
        System.out.println("======= LOW STOCK PRODUCTS =======");
        for(Product product : products.values()) {
            if(product.quantity <= 5) {
                product.displayProduct();
                found = true;
            }
        }
        if(!found) {
            System.out.println("No Low Stock Products");
        }
    }
    public void calculateInventoryValue() {
        double total = 0;
        for(Product product : products.values()) {
            total = total + product.price * product.quantity;
        }
        System.out.println("==============================");
        System.out.printf("Total Inventory Value : Rs. %.2f%n", total);
        System.out.println("==============================");
    }
}