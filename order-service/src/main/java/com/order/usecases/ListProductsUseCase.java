package com.order.usecases;


import java.util.List;

import com.order.domain.Product;
import com.order.port.ProductRepositoryPort;

public class ListProductsUseCase {
  private final ProductRepositoryPort repo;

  public ListProductsUseCase(ProductRepositoryPort repo) {
    this.repo = repo;
  }

  public List<Product> execute() {
    return repo.findAll();
  }
}
