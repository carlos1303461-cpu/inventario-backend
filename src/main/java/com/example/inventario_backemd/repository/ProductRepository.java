package com.example.inventario_backemd.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.inventario_backemd.model.Product;

public interface ProductRepository extends JpaRepository<Product, Long> {
    
}
