package com.example.phamkhahao_22674001_onck.controller;

import org.springframework.ui.Model;
import com.example.phamkhahao_22674001_onck.entity.Product;
import com.example.phamkhahao_22674001_onck.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

@Controller
public class ProductController {

    @Autowired
    private ProductService service;

    @GetMapping("/products")
    public String list(@RequestParam(required = false) String keyword, Model model) {

        List<Product> list = (keyword != null)
                ? service.search(keyword)
                : service.getAll();

        model.addAttribute("products", list);
        model.addAttribute("keyword", keyword);

        return "products";
    }
}
