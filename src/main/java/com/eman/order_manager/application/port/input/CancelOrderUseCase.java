package com.eman.order_manager.application.port.input;


import com.eman.order_manager.application.dto.OrderResponseDto;
import java.util.UUID;

public interface CancelOrderUseCase {
    OrderResponseDto execute(UUID orderId);
}
