package com.leo.di.app.spring_di.controllers;

import org.springframework.web.bind.annotation.RestController;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.http.ResponseEntity;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.RequestMapping;
import com.leo.di.app.spring_di.models.Product;
import com.leo.di.app.spring_di.services.ProductServices;

import java.util.List;



// El controlador es singleton por defecto
@RestController
@RequestMapping("/api")
public class SomeController {
    @Autowired
    private ProductServices service;

    @GetMapping
    public List<Product> list(){
        return service.findAll();
    }
    
    @GetMapping("/{id}")
    public Product show(@PathVariable Long id){
        return service.findById(id);
    }


    // endpoint que recibe un JSON { "name": "...", "price": 123 }
    @PostMapping
    public ResponseEntity<Long> saveProduct(@RequestBody Product product) {
        if (product == null || product.getName() == null || product.getPrice() == null) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).build();
        }
        Long id = service.saveProduct(product.getName(), product.getPrice());
        return ResponseEntity.status(HttpStatus.CREATED).body(id);
    }

    @PatchMapping("/{id}")
    public Product updateProductById(@PathVariable Long id, @RequestBody Product product){
        if (product == null || product.getName() == null || product.getPrice() == null) {
            throw new IllegalArgumentException("Product name and price must not be null");
        }
        return service.updateProductById(id, product.getName(), product.getPrice());
    }

    @DeleteMapping("/{id}")
    public boolean deleteProductById(@PathVariable Long id){
        return service.deleteProduct(id);
    }

}
