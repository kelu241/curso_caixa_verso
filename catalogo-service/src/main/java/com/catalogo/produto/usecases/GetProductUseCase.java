package com.catalogo.produto.usecases;

import com.catalogo.produto.domain.Product;
import com.catalogo.produto.ports.ProductRepositoryPort;
import java.util.UUID;

import com.catalogo.produto.exception.NotFoundException;

public class GetProductUseCase {
  private final ProductRepositoryPort repo;

  public GetProductUseCase(ProductRepositoryPort repo) {
    this.repo = repo;
  }

  public Product execute(UUID id) {
    return repo.findById(id).orElseThrow(() -> new NotFoundException("Product not found: " + id));
  }
}
