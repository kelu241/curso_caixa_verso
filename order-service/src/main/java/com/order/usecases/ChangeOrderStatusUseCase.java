package com.order.usecases;
import com.order.domain.OrderStatus;
import com.order.domain.OrderStatusTransitionPolicy;
import com.order.port.OrderRepositoryPort;
import java.util.UUID;

public class ChangeOrderStatusUseCase {
  private final OrderRepositoryPort repo;

  public ChangeOrderStatusUseCase(OrderRepositoryPort repo) {
    this.repo = repo;
  }

  public void execute(UUID orderId, OrderStatus newStatus) {
    var order = repo.findById(orderId)
        .orElseThrow(() -> new IllegalArgumentException("Order not found"));

    if (!OrderStatusTransitionPolicy.canTransition(order.getStatus(), newStatus)) {
      throw new IllegalStateException("Invalid status transition: " + order.getStatus() + " -> " + newStatus);
    }

    order.setStatus(newStatus);
    repo.save(order);
  }
}
