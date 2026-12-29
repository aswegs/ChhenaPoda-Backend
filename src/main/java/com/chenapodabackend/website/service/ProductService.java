package com.chenapodabackend.website.service;

import com.chenapodabackend.website.entity.Product;
import com.chenapodabackend.website.repository.ProductRepository;

import java.util.List;

public class ProductService {

    private final ProductRepository repo;
    public ProductService(ProductRepository repo) { this.repo = repo; }
    public List<Product> all() { return repo.findAll(); }
}
