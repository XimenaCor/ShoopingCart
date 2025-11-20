package com.example.demo.service;

import com.example.demo.model.Product;
import org.springframework.stereotype.Service;
import org.springframework.web.context.annotation.SessionScope;

import java.util.ArrayList;
import java.util.List;

@Service
@SessionScope  // un carrito por sesión de usuario
public class CartService {

    private final List<Product> cart = new ArrayList<>();

    public void add(Product p) {
        if (p != null) cart.add(p);
    }

    public void remove(Long id) {
        if (id != null) cart.removeIf(x -> id.equals(x.getId()));
    }

    public List<Product> getAll() {
        return new ArrayList<>(cart);
    }

    public void clear() {
        cart.clear();
    }

    public double getTotal() {
        return cart.stream()
                .mapToDouble(Product::getPrice) // usa el getter
                .sum();
    }
}
