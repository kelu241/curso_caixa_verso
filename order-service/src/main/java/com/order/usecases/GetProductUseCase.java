package com.order.usecases;

import com.order.domain.Product;
import com.order.excepiton.NotFoundException;
import com.order.port.ProductRepositoryPort;

import java.util.UUID;

public class GetProductUseCase {
  private final ProductRepositoryPort repo;

  public GetProductUseCase(ProductRepositoryPort repo) {
    this.repo = repo;
  }

  public Product execute(UUID id) {
    return repo.findById(id).orElseThrow(() -> new NotFoundException("Product not found: " + id));
  }
}
