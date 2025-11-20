package com.example.demo.controller;

import com.example.demo.service.DatabaseExportService;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/admin")
public class AdminController {

    private final DatabaseExportService exportService;

    public AdminController(DatabaseExportService exportService) {
        this.exportService = exportService;
    }

    @GetMapping("/export")
    public ResponseEntity<byte[]> exportSql() {
        byte[] data = exportService.exportDatabaseToSql();
        return ResponseEntity.ok()
            .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=products_export.sql")
            .contentType(MediaType.APPLICATION_OCTET_STREAM)
            .body(data);
    }
}
