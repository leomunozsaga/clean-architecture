package com.leo.di.app.spring_di.services;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.leo.di.app.spring_di.models.Product;
import com.leo.di.app.spring_di.repositories.ProductRepository;

@Service
public class ProductServicesImpl implements ProductServices {
    // inyección de dependencia por atributo
    // el contenedor de spring inyecta la instancia singleton del repositorio
    //@Autowired
    private ProductRepository productRepository;
    // la desventaja de la inyección por atributo es que no se puede hacer la inyección
    // de dependencias en tiempo de ejecución, ya que el contenedor de spring se encarga
    // de crear la instancia y no se puede cambiar
    // Además, hay una fuerte acoplamiento entre las clases, lo que dificulta
    // la realización de pruebas unitarias, ya que no se pueden mockear las dependencias

    // inyección de dependencia por constructor
    // es la forma recomendada por spring, ya que permite hacer la inyección. No requiere
    // la anotación @Autowired, pero se puede usar si se desea
    public ProductServicesImpl(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    @Override
    public List<Product> findAll(){
     
        return productRepository.findAll().stream().map(p->{
            //Double priceTax = p.getPrice()*1.25d;
            Product newProducto = (Product) p.clone();
            //newProducto.setPrice(priceTax.longValue());

            return newProducto;
            }).collect(Collectors.toList());
    }
    @Override
    public Product findById(Long id){

        return productRepository.findById(id);
    }
//    @Autowired
//    public void setProductRepository(ProductRepository productRepository) {
//        this.productRepository = productRepository;
//    }

    @Override
    public Long saveProduct(String name, Long price) {
        return productRepository.saveProduct(name, price);
    }

    @Override
    public Product updateProductById(Long id, String name, Long price) {
       Product p = productRepository.findById(id);
         if(p != null){
          p.setName(name);
          p.setPrice(price);
          return p;
         }else{
            return null;
         }
    }

    @Override
    public boolean deleteProduct(Long id) {
        return productRepository.deleteProductById(id);
    }

}
