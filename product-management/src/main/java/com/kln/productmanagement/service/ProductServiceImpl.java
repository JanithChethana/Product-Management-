package com.kln.productmanagement.service;

import com.kln.productmanagement.dto.ProductDTO;
import com.kln.productmanagement.model.Product;
import com.kln.productmanagement.repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class ProductServiceImpl implements ProductService {

    @Autowired
    private ProductRepository productRepository;

    @Override
    public Product addProduct(ProductDTO productDTO) {
        Product product = new Product();
        product.setProductName(productDTO.getProductName());
        product.setCategory(productDTO.getCategory());
        product.setPrice(productDTO.getPrice());
        product.setQuantity(productDTO.getQuantity());
        return productRepository.save(product);
    }

    @Override
    public List<Product> getAllProducts() {
        return productRepository.findAll();
    }

    @Override
    public List<Product> searchProducts(String name) {
        return productRepository.findByProductNameIgnoreCase(name);
    }

    @Override
    public void deleteProductByName(String name) {
        List<Product> products = productRepository.findByProductNameIgnoreCase(name);
        productRepository.deleteAll(products);
    }
}