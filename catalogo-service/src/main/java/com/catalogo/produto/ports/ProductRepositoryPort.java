package com.catalogo.produto.ports;

import com.catalogo.produto.domain.Product;


import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface ProductRepositoryPort {
  Optional<Product> findById(UUID id);
  List<Product> findAll();
}
