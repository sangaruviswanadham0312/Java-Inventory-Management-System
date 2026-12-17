package com.inventory;

class InsufficientStockException extends Exception {
    static final long serialVersionUID = 1L;
    InsufficientStockException(String message) {
        super(message);
    }
}