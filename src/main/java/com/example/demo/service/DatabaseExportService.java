package com.example.demo.service;

import com.example.demo.model.Product;
import com.example.demo.repository.ProductRepo;
import org.springframework.stereotype.Service;

import java.nio.charset.StandardCharsets;
import java.util.List;

@Service
public class DatabaseExportService {

    private final ProductRepo repo;

    public DatabaseExportService(ProductRepo repo) { this.repo = repo; }

    public byte[] exportDatabaseToSql() {
        List<Product> products = repo.findAll();
        StringBuilder sb = new StringBuilder();
        sb.append("-- Export Products\n");
        sb.append("CREATE TABLE IF NOT EXISTS product (\n");
        sb.append("  id BIGINT PRIMARY KEY,\n");
        sb.append("  name VARCHAR(255),\n");
        sb.append("  price DOUBLE\n");
        sb.append(");\n\n");
        for (Product p : products) {
            String name = p.getName() == null ? "" : p.getName().replace("'", "''");
            sb.append(String.format(
                "INSERT INTO product (id, name, price) VALUES (%d, '%s', %.2f);\n",
                p.getId(), name, p.getPrice()
            ));
        }
        return sb.toString().getBytes(StandardCharsets.UTF_8);
    }
}
