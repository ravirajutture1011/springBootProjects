package com.example.ecommerseSpringBoot.repo;

import com.example.ecommerseSpringBoot.model.Product;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductRepo extends JpaRepository<Product,Integer> {
}
