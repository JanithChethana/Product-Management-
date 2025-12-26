package com.kln.productmanagement.service;

import com.kln.productmanagement.dto.ProductDTO;
import com.kln.productmanagement.model.Product;
import java.util.List;

public interface ProductService {
    Product addProduct(ProductDTO productDTO);
    List<Product> getAllProducts();
    List<Product> searchProducts(String name);
    void deleteProductByName(String name);
}