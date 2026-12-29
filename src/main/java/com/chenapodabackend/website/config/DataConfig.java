package com.chenapodabackend.website.config;

import com.chenapodabackend.website.entity.Product;
import com.chenapodabackend.website.repository.ProductRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;

import java.util.List;

public class DataConfig {
        @Bean
        CommandLineRunner seed(ProductRepository repo) {
            return args -> {
                if (repo.count() == 0) {
                    repo.saveAll(List.of(
                            new Product("Traditional Chhena Poda", 250, "Authentic Odisha-style baked cheesecake."),
                            new Product("Special Chhena Poda", 350, "Rich and delicious traditional sweet."),
                            new Product("Mini Chhena Poda", 120, "A small treat for sweet lovers.")));
                }
            };
        }
}
