
package com.order.usecases; 
import com.order.domain.Order;
import com.order.excepiton.NotFoundException;
import com.order.port.OrderRepositoryPort;  

import java.util.UUID;

public class GetOrderUseCase {
  private final OrderRepositoryPort repo;

  public GetOrderUseCase(OrderRepositoryPort repo) {
    this.repo = repo;
  }

  public Order execute(UUID id) {
    return repo.findById(id).orElseThrow(() -> new NotFoundException("Order not found: " + id));
  }
}
