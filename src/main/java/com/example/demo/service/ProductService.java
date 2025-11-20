package com.example.demo.service;

import com.example.demo.model.Product;
import com.example.demo.repository.ProductRepo;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class ProductService {

    private final ProductRepo repo;

    public ProductService(ProductRepo repo) { this.repo = repo; }

    public List<Product> getAllProducts() {
        List<Product> products = repo.findAll();
        return products != null ? products : List.of();
    }

    public Product getProductById(Long id) { return repo.findById(id).orElse(null); }

    public Product saveProduct(Product product) { return repo.save(product); }

    public void deleteProduct(Long id) { repo.deleteById(id); }
}
