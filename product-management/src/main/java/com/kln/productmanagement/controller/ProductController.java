package com.kln.productmanagement.controller;

import com.kln.productmanagement.dto.ProductDTO;
import com.kln.productmanagement.model.Product;
import com.kln.productmanagement.service.ProductService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/products")
public class ProductController {

    @Autowired
    private ProductService productService;

    @PostMapping
    public Product addProduct(@Valid @RequestBody ProductDTO productDTO) {
        return productService.addProduct(productDTO);
    }

    @GetMapping
    public List<Product> getAllProducts() {
        return productService.getAllProducts();
    }

    @GetMapping("/category/{category}")
    public List<Product> getByCategory(@PathVariable String category) {
        return productService.searchProducts(category);
    }

    @DeleteMapping("/{name}")
    public String deleteProduct(@PathVariable String name) {
        productService.deleteProductByName(name);
        return "Product deleted successfully";
    }
}