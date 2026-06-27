package com.eman.order_manager.application.port.output;

import com.eman.order_manager.domain.model.Order;
import java.util.Optional;
import java.util.UUID;

public interface OrderRepository {
    Order save(Order order);
    Optional<Order> findById(UUID id);
    void deleteById(UUID id);
    boolean existsById(UUID id);
}
