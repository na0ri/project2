package com.project2.project2.support;

import com.project2.project2.support.exception.ProductNotFoundException;
import java.util.function.Supplier;
public class ProductExceptionSupplier {
    public static Supplier<ProductNotFoundException> productNotFound(Long id) {
        return () -> new ProductNotFoundException(id);
    }
}