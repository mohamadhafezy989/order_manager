package com.eman.order_manager.application.dto;


import lombok.Data;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

@Data
public class OrderResponseDto {
    private UUID id;
    private UUID customerId;
    private BigDecimal totalPrice;
    private String status;
    private LocalDateTime createdAt;
    private String description;
}
