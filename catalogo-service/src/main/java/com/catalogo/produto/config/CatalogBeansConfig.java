package com.catalogo.produto.config;


import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.catalogo.produto.persistence.ProductRepositoryJpaAdapter;
import com.catalogo.produto.ports.ProductRepositoryPort;
import com.catalogo.produto.repository.SpringDataProductRepository;
import com.catalogo.produto.usecases.GetProductUseCase;
import com.catalogo.produto.usecases.ListProductsUseCase;

@Configuration
public class CatalogBeansConfig {

  @Bean
  ProductRepositoryPort productRepositoryPort(SpringDataProductRepository jpa) {
    return new ProductRepositoryJpaAdapter(jpa);
  }

  @Bean
  GetProductUseCase getProductUseCase(ProductRepositoryPort repo) {
    return new GetProductUseCase(repo);
  }

  @Bean
  ListProductsUseCase listProductsUseCase(ProductRepositoryPort repo) {
    return new ListProductsUseCase(repo);
  }
}
