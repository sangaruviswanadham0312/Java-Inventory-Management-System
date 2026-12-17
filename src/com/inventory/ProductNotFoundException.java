package com.inventory;

class ProductNotFoundException extends Exception {
    static final long serialVersionUID = 1L;
    ProductNotFoundException(String message) {
        super(message);
    }
}