package com.order.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.order.persistence.OrderRepositoryJpaAdapter;
import com.order.persistence.ProductRepositoryJpaAdapter;
import com.order.port.CatalogQueryPort;
import com.order.port.OrderRepositoryPort;
import com.order.port.ProductRepositoryPort;
import com.order.repository.SpringDataOrderRepository;
import com.order.repository.SpringDataProductRepository;
import com.order.usecases.ChangeOrderStatusUseCase;
import com.order.usecases.CreateOrderUseCase;
import com.order.usecases.GetOrderUseCase;
import com.order.usecases.GetProductUseCase;

@Configuration
public class OrdersBeansConfig {

  @Bean
  OrderRepositoryPort orderRepositoryPort(SpringDataOrderRepository jpa) {
    return new OrderRepositoryJpaAdapter(jpa);
  }

  /**
   * Adapter interno (MONÓLITO):
   * Implementa a porta de consulta ao catálogo chamando o caso de uso de Catalog
   * internamente.
   * Na migração para SOA, este Bean vira um HTTP client mantendo a mesma
   * interface.
   */
  @Bean
  CatalogQueryPort catalogQueryPort(GetProductUseCase getProductUseCase) {
    return productId -> {
      var p = getProductUseCase.execute(productId);
      return new CatalogQueryPort.ProductSnapshot(p.id(), p.name(), p.price());
    };
  }

  @Bean
  CreateOrderUseCase createOrderUseCase(CatalogQueryPort catalog, OrderRepositoryPort repo) {
    return new CreateOrderUseCase(catalog, repo);
  }

  @Bean
  GetOrderUseCase getOrderUseCase(OrderRepositoryPort repo) {
    return new GetOrderUseCase(repo);
  }

  @Bean
  ChangeOrderStatusUseCase changeOrderStatusUseCase(OrderRepositoryPort repo) {
    return new ChangeOrderStatusUseCase(repo);
  }

  @Bean
  GetProductUseCase getProductUseCase(ProductRepositoryPort repo) {
    return new GetProductUseCase(repo);
  }

  @Bean
  ProductRepositoryPort productRepositoryPort(SpringDataProductRepository jpa) {
    return new ProductRepositoryJpaAdapter(jpa);
  }
}
