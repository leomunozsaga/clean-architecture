package com.leo.di.app.spring_di.repositories;

import java.util.List;

import com.leo.di.app.spring_di.models.Product;

public interface ProductRepository {
//getAll
List<Product> findAll();
//getById
Product findById(Long id);
//post
Long saveProduct(String name, Long price);
Product updateProductById(Long id, String name, Long price);
boolean deleteProductById(Long id);
}
