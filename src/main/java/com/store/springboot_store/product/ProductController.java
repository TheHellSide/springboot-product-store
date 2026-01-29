package com.store.springboot_store.product;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api/v1/product")
public class ProductController {
    private final ProductService productService;

    @Autowired
    public ProductController(ProductService productService) {
        this.productService = productService;
    }

    @GetMapping
    public List<Product> getAllProducts() {
        return productService.getAll();
    }

    @PostMapping("/single")
    public void createProduct(
            @RequestBody Product product
    ) {
        productService.addSingleProduct(product);
    }

    @PostMapping("/bulk")
    public void createProduct(
            @RequestBody List<Product> products
    ) {
        productService.addProductList(products);
    }

    @DeleteMapping(path = "{product_id}")
    public void deleteProduct(
            @PathVariable("product_id") Long id
    ) {
        productService.removeProduct(id);
    }

}
