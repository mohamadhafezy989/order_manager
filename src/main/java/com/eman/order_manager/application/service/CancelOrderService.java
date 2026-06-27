package com.eman.order_manager.application.service;


import com.eman.order_manager.application.port.input.CancelOrderUseCase;
import com.eman.order_manager.application.port.output.OrderRepository;
import com.eman.order_manager.application.dto.OrderResponseDto;
import com.eman.order_manager.domain.model.Order;
import com.eman.order_manager.domain.exception.DomainException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class CancelOrderService implements CancelOrderUseCase {

    private final OrderRepository orderRepository;

    @Override
    public OrderResponseDto execute(UUID orderId) {

        Order existingOrder = orderRepository.findById(orderId)
                .orElseThrow(() -> new DomainException("سفارش با این شناسه وجود ندارد"));

        // cancell order
        Order cancelledOrder = existingOrder.cancel();

        // ۳. ذخیره‌سازی سفارش لغو شده
        Order savedOrder = orderRepository.save(cancelledOrder);

        // ۴. ساخت پاسخ
        return mapToResponseDto(savedOrder);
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
