package com.example.demo.controller;

import com.example.demo.model.Product;
import com.example.demo.service.ProductService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/products")
public class ProductController {

    private final ProductService service;

    public ProductController(ProductService service) { this.service = service; }

    @GetMapping("/")
    public String rootRedirect() { return "redirect:/products"; }

    @GetMapping
    public String list(Model model) {
        model.addAttribute("products", service.getAllProducts());
        return "productos";
    }

    @GetMapping("/new")
    public String newProduct(Model model) {
        model.addAttribute("product", new Product());
        return "formulario-producto";
    }

    @PostMapping("/save")
    public String save(@ModelAttribute("product") Product product) {
        service.saveProduct(product);
        return "redirect:/products";
    }

    @GetMapping("/edit/{id}")
    public String edit(@PathVariable Long id, Model model) {
        model.addAttribute("product", service.getProductById(id));
        return "formulario-producto";
    }

    @GetMapping("/delete/{id}")
    public String delete(@PathVariable Long id) {
        service.deleteProduct(id);
        return "redirect:/products";
    }
}
