package com.eman.order_manager.application.service;


import com.eman.order_manager.application.port.input.GetOrderUseCase;
import com.eman.order_manager.application.port.output.OrderRepository;
import com.eman.order_manager.application.dto.OrderResponseDto;
import com.eman.order_manager.domain.model.Order;
import com.eman.order_manager.domain.exception.DomainException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class GetOrderService implements GetOrderUseCase {

    private final OrderRepository orderRepository;

    @Override
    public OrderResponseDto execute(UUID orderId) {
        Order order = orderRepository.findById(orderId)
                .orElseThrow(() -> new DomainException("سفارش با این شناسه وجود ندارد"));

        return mapToResponseDto(order);
    }

    private OrderResponseDto mapToResponseDto(Order order) {
        OrderResponseDto dto = new OrderResponseDto();
        dto.setId(order.getId());
        dto.setCustomerId(order.getCustomerId());
        dto.setTotalPrice(order.getTotalPrice());
        dto.setStatus(order.getStatus().name());
        dto.setCreatedAt(order.getCreatedAt());
        dto.setDescription(order.getDescription());
        return dto;
    }
}
