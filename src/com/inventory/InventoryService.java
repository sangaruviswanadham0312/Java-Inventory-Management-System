package com.inventory;

interface InventoryService {
    void addProduct();
    void searchProduct() throws ProductNotFoundException;
    void updateProduct() throws ProductNotFoundException;
    void deleteProduct() throws ProductNotFoundException;
    void displayAllProducts();
    void addStock() throws ProductNotFoundException;
    void sellProduct() throws ProductNotFoundException,InsufficientStockException;
    void lowStockAlert();
    void calculateInventoryValue();
}