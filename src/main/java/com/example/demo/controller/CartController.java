package com.example.demo.controller;

import com.example.demo.model.Product;
import com.example.demo.service.CartService;
import com.example.demo.service.ProductService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/cart")
public class CartController {

    private final CartService cartService;
    private final ProductService productService;

    public CartController(CartService cartService, ProductService productService) {
        this.cartService = cartService;
        this.productService = productService;
    }

    @GetMapping
    public String view(Model model) {
        model.addAttribute("cartItems", cartService.getAll());
        model.addAttribute("total", String.format("%.2f", cartService.getTotal()));
        return "cart";
    }

    @PostMapping("/add/{id}")
    public String add(@PathVariable Long id) {
        Product p = productService.getProductById(id);
        if (p != null) cartService.add(p);
        return "redirect:/cart";
    }

    @GetMapping("/remove/{id}")
    public String remove(@PathVariable Long id) {
        cartService.remove(id);
        return "redirect:/cart";
    }

    @GetMapping("/clear")
    public String clear() {
        cartService.clear();
        return "redirect:/cart";
    }
}
