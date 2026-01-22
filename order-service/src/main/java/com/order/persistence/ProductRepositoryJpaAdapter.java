package com.order.persistence;

import com.order.domain.Product;
import com.order.port.ProductRepositoryPort;
import com.order.repository.SpringDataProductRepository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public class ProductRepositoryJpaAdapter implements ProductRepositoryPort {
  private final SpringDataProductRepository jpa;

  public ProductRepositoryJpaAdapter(SpringDataProductRepository jpa) {
    this.jpa = jpa;
  }

  @Override
  public Optional<Product> findById(UUID id) {
    return jpa.findById(id).map(e -> new Product(e.getId(), e.getName(), e.getPrice()));
  }

  @Override
  public List<Product> findAll() {
    return jpa.findAll().stream()
        .map(e -> new Product(e.getId(), e.getName(), e.getPrice()))
        .toList();
  }
}
