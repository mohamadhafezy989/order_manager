package com.eman.order_manager.application.service;


import com.eman.order_manager.application.port.input.CreateOrderUseCase;
import com.eman.order_manager.application.port.output.OrderRepository;
import com.eman.order_manager.application.port.output.CustomerRepository;
import com.eman.order_manager.application.dto.OrderRequestDto;
import com.eman.order_manager.application.dto.OrderResponseDto;
import com.eman.order_manager.domain.model.Order;
import com.eman.order_manager.domain.model.OrderStatus;
import com.eman.order_manager.domain.model.Customer;
import com.eman.order_manager.domain.exception.DomainException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

@Service
@RequiredArgsConstructor  // Constructor Injection با Lombok
public class CreateOrderService implements CreateOrderUseCase {

    private final OrderRepository orderRepository;
    private final CustomerRepository customerRepository;

    @Override
    public OrderResponseDto execute(OrderRequestDto requestDto) {
        // ۱. اعتبارسنجی ورودی
        if (requestDto.getCustomerId() == null) {
            throw new IllegalArgumentException("شناسه مشتری الزامی است");
        }
        if (requestDto.getTotalPrice() == null || requestDto.getTotalPrice().compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("قیمت سفارش باید بیشتر از صفر باشد");
        }

        // ۲. بررسی وجود مشتری (استفاده از Port خروجی)
        Customer customer = customerRepository.findById(requestDto.getCustomerId())
                .orElseThrow(() -> new DomainException("مشتری با این شناسه وجود ندارد"));

        // ۳. اعتبارسنجی مشتری با منطق حوزه
        if (!customer.isValidForOrder()) {
            throw new DomainException("مشتری فعال نیست یا اطلاعات آن کامل نمی‌باشد");
        }

        // ۴. ساخت Entity سفارش با استفاده از Builder
        Order order = Order.builder()
                .id(UUID.randomUUID())
                .customerId(customer.getId())
                .totalPrice(requestDto.getTotalPrice())
                .status(OrderStatus.PENDING)
                .createdAt(LocalDateTime.now())
                .description(requestDto.getDescription())
                .build();

        // ۵. ذخیره‌سازی سفارش (استفاده از Port خروجی)
        Order savedOrder = orderRepository.save(order);

        // ۶. تبدیل به DTO پاسخ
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
