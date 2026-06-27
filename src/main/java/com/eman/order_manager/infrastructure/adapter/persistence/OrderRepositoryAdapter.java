package com.eman.order_manager.infrastructure.adapter.persistence;


import com.eman.order_manager.application.port.output.OrderRepository;
import com.eman.order_manager.domain.model.Order;
import com.eman.order_manager.domain.model.OrderStatus;
import com.eman.order_manager.infrastructure.adapter.persistence.entity.OrderJpaEntity;
import com.eman.order_manager.infrastructure.adapter.persistence.repository.OrderJpaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import java.util.Optional;
import java.util.UUID;

@Component
@RequiredArgsConstructor
public class OrderRepositoryAdapter implements OrderRepository {

    private final OrderJpaRepository jpaRepository;

    @Override
    public Order save(Order order) {
        // convert Domain to JPA Entity
        OrderJpaEntity entity = new OrderJpaEntity();
        entity.setId(order.getId());
        entity.setCustomerId(order.getCustomerId());
        entity.setTotalPrice(order.getTotalPrice());
        entity.setStatus(order.getStatus().name());
        entity.setCreatedAt(order.getCreatedAt());
        entity.setDescription(order.getDescription());

        
        OrderJpaEntity saved = jpaRepository.save(entity);

        // convert JPA Entity to Domain
        return Order.builder()
                .id(saved.getId())
                .customerId(saved.getCustomerId())
                .totalPrice(saved.getTotalPrice())
                .status(OrderStatus.valueOf(saved.getStatus()))
                .createdAt(saved.getCreatedAt())
                .description(saved.getDescription())
                .build();
    }

    @Override
    public Optional<Order> findById(UUID id) {
        return jpaRepository.findById(id)
                .map(entity -> Order.builder()
                        .id(entity.getId())
                        .customerId(entity.getCustomerId())
                        .totalPrice(entity.getTotalPrice())
                        .status(OrderStatus.valueOf(entity.getStatus()))
                        .createdAt(entity.getCreatedAt())
                        .description(entity.getDescription())
                        .build()
                );
    }

    @Override
    public void deleteById(UUID id) {
        jpaRepository.deleteById(id);
    }

    @Override
    public boolean existsById(UUID id) {
        return jpaRepository.existsById(id);
    }
}