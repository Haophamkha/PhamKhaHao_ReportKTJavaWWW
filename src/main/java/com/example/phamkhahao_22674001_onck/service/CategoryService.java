package com.example.phamkhahao_22674001_onck.service;

import com.example.phamkhahao_22674001_onck.entity.Category;
import com.example.phamkhahao_22674001_onck.repository.CategoryRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CategoryService {
    @Autowired
    private CategoryRepository repo;

    public List<Category> getAll() {
        return repo.findAll();
    }
}
