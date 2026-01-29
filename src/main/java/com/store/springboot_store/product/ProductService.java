package com.store.springboot_store.product;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductService {
    private final ProductRepository productRepository;

    @Autowired
    public ProductService(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    public List<Product> getAll() {
        return productRepository.findAll();
    }

    public void addSingleProduct(
            Product product
    ) {
        productRepository.save(product);
    }

    public void addProductList(
            List<Product> products
    ) {
        productRepository.saveAll(products);
    }

    public void removeProduct(
            Long id
    ) {
        productRepository.deleteById(id);
    }
}
