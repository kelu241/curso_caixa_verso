package com.order.port;



import java.util.List;
import java.util.Optional;
import java.util.UUID;

import com.order.domain.Product;

public interface ProductRepositoryPort {
  Optional<Product> findById(UUID id);
  List<Product> findAll();
}
