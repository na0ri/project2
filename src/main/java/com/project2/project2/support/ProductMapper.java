package com.project2.project2.support;

import com.project2.project2.api.request.UpdateProductRequest;
import org.springframework.stereotype.Component;
import com.project2.project2.api.request.ProductRequest;
import com.project2.project2.api.response.ProductResponse;
import com.project2.project2.domain.Product;

@Component
public class ProductMapper {

    public Product toProduct (ProductRequest productRequest) {
        return new Product (productRequest.getName());
    }


    public Product toProduct (Product product, UpdateProductRequest updateProductRequest) {
        product.setName (updateProductRequest.getName());
        return product;
    }

    public ProductResponse toProductResponse (Product product) {
        return new ProductResponse (product.getId(), product.getName());
    }
}