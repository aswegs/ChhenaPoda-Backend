package com.chenapodabackend.website.controller;

import com.chenapodabackend.website.entity.Product;
import com.chenapodabackend.website.service.ProductService;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.List;

public class ProductController {

    private final ProductService service;

    public ProductController(ProductService service) {
        this.service = service;
    }

    @GetMapping
    public List<Product> all() {
        return service.all();
    }
}