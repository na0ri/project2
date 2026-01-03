package com.project2.project2.support.exception;

public class ProductNotFoundException extends RuntimeException {
    public ProductNotFoundException (Long id) {
        super (String.format("Product with %d not found", id));
    }
}