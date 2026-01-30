package com.example.inventario_backemd.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.inventario_backemd.exception.ProductNotFoundException;
import com.example.inventario_backemd.model.Product;
import com.example.inventario_backemd.repository.ProductRepository;

@Service
public class ProductService {
  private final ProductRepository productRepository;

  public ProductService(ProductRepository productRepository) {
    this.productRepository = productRepository;
  }

  public List<Product> findAll() {
    return this.productRepository.findAll();
  }

  public Product findById(Long id) {
    return productRepository.findById(id)
        .orElseThrow(() -> new ProductNotFoundException(id));
  }

  public Product create(Product product) {
    product.setId(null);
    return productRepository.save(product);
  }

  public Product update(Long id, Product product) {
    Product existing = findById(id); // valida existencia
    existing.setNombre(product.getNombre());
    existing.setDescripcion(product.getDescripcion());
    existing.setCantidad(product.getCantidad());
    existing.setPrecio(product.getPrecio());
    return productRepository.save(existing);
  }

  public void delete(Long id) {
    Product existing = findById(id); // lanza error si no existe
    productRepository.delete(existing);
  }
}
