package com.eman.order_manager.application.port.input;

import com.eman.order_manager.application.dto.OrderRequestDto;
import com.eman.order_manager.application.dto.OrderResponseDto;

public interface CreateOrderUseCase {
    OrderResponseDto execute(OrderRequestDto requestDto);
}

