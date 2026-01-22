package com.order.usecases;
import com.order.domain.Order;
import com.order.domain.OrderItem;
import com.order.port.CatalogQueryPort;
import com.order.port.OrderRepositoryPort;
import java.util.List;
import java.util.UUID;

public class CreateOrderUseCase {
  private final CatalogQueryPort catalog;
  private final OrderRepositoryPort repo;

  public CreateOrderUseCase(CatalogQueryPort catalog, OrderRepositoryPort repo) {
    this.catalog = catalog;
    this.repo = repo;
  }

  public Order execute(List<CreateItem> items) {
    if (items == null || items.isEmpty()) {
      throw new IllegalArgumentException("Order must have at least 1 item");
    }

    var orderItems = items.stream().map(i -> {
      var product = catalog.getProduct(i.productId());
      return new OrderItem(product.id(), i.quantity(), product.price());
    }).toList();

    var order = Order.newOrder(orderItems);
    return repo.save(order);
  }

  public record CreateItem(UUID productId, int quantity) {}
}
