package com.catalogo.produto.usecases;

import java.util.List;

import com.catalogo.produto.domain.Product;
import com.catalogo.produto.ports.ProductRepositoryPort;

public class ListProductsUseCase {
  private final ProductRepositoryPort repo;

  public ListProductsUseCase(ProductRepositoryPort repo) {
    this.repo = repo;
  }

  public List<Product> execute() {
    return repo.findAll();
  }
}
