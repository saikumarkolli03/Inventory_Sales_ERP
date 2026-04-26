package com.sai.erp.system.service;

import com.sai.erp.system.entity.Product;
import com.sai.erp.system.repository.ProductRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductService {

    private final ProductRepository repo;

    public ProductService(ProductRepository repo) {
        this.repo = repo;
    }

    public List<Product> getAll() {
        return repo.findAll();
    }

    public Product save(Product product) {
        return repo.save(product);
    }

    public Product update(Long id, Product p) {
        Product product = repo.findById(id).orElseThrow();
        product.setName(p.getName());
        product.setPrice(p.getPrice());
        product.setStock(p.getStock());
        return repo.save(product);
    }

    public void delete(Long id) {
        repo.deleteById(id);
    }
}