package com.chenapodabackend.website.repository;

import com.chenapodabackend.website.entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductRepository extends JpaRepository<Product, Long> {


}
