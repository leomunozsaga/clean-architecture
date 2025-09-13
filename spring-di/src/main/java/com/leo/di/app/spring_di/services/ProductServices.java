package com.leo.di.app.spring_di.services;

import java.util.List;

import com.leo.di.app.spring_di.models.Product;

public interface ProductServices {
    List<Product> findAll();
    Product findById(Long id);
    Long saveProduct(String name, Long price);
    Product updateProductById(Long id, String name, Long price);
    boolean deleteProduct(Long id);
}
