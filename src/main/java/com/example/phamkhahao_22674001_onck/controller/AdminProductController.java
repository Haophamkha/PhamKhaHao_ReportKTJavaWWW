package com.example.phamkhahao_22674001_onck.controller;

import org.springframework.ui.Model;
import com.example.phamkhahao_22674001_onck.entity.Product;
import com.example.phamkhahao_22674001_onck.service.CategoryService;
import com.example.phamkhahao_22674001_onck.service.ProductService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/admin/products")
public class AdminProductController {

    @Autowired
    private ProductService service;

    @Autowired
    private CategoryService categoryService;

    @GetMapping
    public String list(Model model) {

        System.out.println("👉 ENTER /admin/products");

        System.out.println("👉 PRODUCTS = " + service.getAll());

        model.addAttribute("products", service.getAll());

        return "admin/product-list";
    }

    @GetMapping("/create")
    public String create(Model model) {
        model.addAttribute("product", new Product());
        model.addAttribute("categories", categoryService.getAll());
        return "admin/product-form";
    }

    @GetMapping("/edit/{id}")
    public String edit(@PathVariable Long id, Model model) {
        model.addAttribute("product", service.getById(id));
        model.addAttribute("categories", categoryService.getAll());
        return "admin/product-form";
    }

    @PostMapping("/save")
    public String save(@Valid @ModelAttribute Product product,
                       BindingResult result,
                       Model model,
                       RedirectAttributes ra) {

        if (result.hasErrors()) {
            model.addAttribute("categories", categoryService.getAll());
            return "admin/product-form";
        }

        service.save(product);

        ra.addFlashAttribute("success", "Lưu sản phẩm thành công!");
        return "redirect:/admin/products";
    }

    @GetMapping("/delete/{id}")
    public String delete(@PathVariable Long id,
                         RedirectAttributes ra) {

        service.delete(id);
        ra.addFlashAttribute("success", "Xoá sản phẩm thành công!");
        return "redirect:/admin/products";
    }
}
