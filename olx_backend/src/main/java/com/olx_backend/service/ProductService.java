package com.olx_backend.service;

import com.olx_backend.model.Product;
import com.olx_backend.repository.ProductRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductService {

    private final ProductRepository repo;

    public ProductService(ProductRepository repo){
        this.repo=repo;
    }

    public List<Product> getAllProducts(){
        return repo.findAll();
    }

    public Product addProduct(Product product){
        return repo.save(product);
    }
}