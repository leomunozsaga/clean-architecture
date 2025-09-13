package com.leo.di.app.spring_di.repositories;

import java.util.Arrays;
import java.util.List;
import java.util.ArrayList;
import org.springframework.stereotype.Repository;
import com.leo.di.app.spring_di.models.Product;
// por defecto es singleton.
// el contenedor de spring administra la instancias de las clases anotadas con @Component
// y las inyecta donde se necesiten
@Repository 
public class ProductRepositoryImpl implements ProductRepository {
    private List<Product> data;


    public ProductRepositoryImpl() {
        this.data = new ArrayList<>(Arrays.asList(
            new Product(1L, "Memoria USB 16GB", 150L),
            new Product(2L, "Disco Duro SSD 240GB", 350L),
            new Product(3L, "Monitor 24 Pulgadas", 1250L),
            new Product(4L, "Motherboard ASUS", 900L)
            ));
    }

    @Override
    public List<Product> findAll(){
        return data;
    }

    @Override
    public Product findById(Long id){
        return data.stream().filter(p -> p.getId().equals(id)).findFirst().orElse(null);
    }

    @Override
    public Long saveProduct(String name, Long price) {
        Long id = data.stream().mapToLong(p -> p.getId()).max().orElse(0L) + 1;
        Product newProduct = new Product(id, name, price);
        data.add(newProduct);
        return id;
    }

    @Override
    public Product updateProductById(Long id, String name, Long price) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'updateProduct'");
    }

    @Override
    public boolean deleteProductById(Long id) {
        int initialSize = data.size();
        data.removeIf(p -> p.getId().equals(id));

        if (data.size() < initialSize) {
            return true; // Product was found and removed
        } else {
            return false; // No product with the given ID was found
        }
    }

}
