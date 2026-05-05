package com.example.phamkhahao_22674001_onck.service;

import com.example.phamkhahao_22674001_onck.entity.Product;
import com.example.phamkhahao_22674001_onck.repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductService {
    @Autowired
    private ProductRepository repo;

    public List<Product> getAll() {
        return repo.findAll();
    }

    public List<Product> search(String keyword) {
        return repo.findByNameContainingIgnoreCase(keyword);
    }

    public Product getById(Long id) {
        return repo.findById(id).orElse(null);
    }

    public void save(Product p) {
        repo.save(p);
    }

    public void delete(Long id) {
        repo.deleteById(id);
    }
}
