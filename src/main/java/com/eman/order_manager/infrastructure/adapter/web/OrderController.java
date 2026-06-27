package com.eman.order_manager.infrastructure.adapter.web;


import com.eman.order_manager.application.port.input.CreateOrderUseCase;
import com.eman.order_manager.application.port.input.GetOrderUseCase;
import com.eman.order_manager.application.port.input.CancelOrderUseCase;
import com.eman.order_manager.application.dto.OrderRequestDto;
import com.eman.order_manager.application.dto.OrderResponseDto;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.UUID;

@RestController
@RequestMapping("/api/orders")
@RequiredArgsConstructor
public class OrderController {

    private final CreateOrderUseCase createOrderUseCase;
    private final GetOrderUseCase getOrderUseCase;
    private final CancelOrderUseCase cancelOrderUseCase;

    @PostMapping
    public ResponseEntity<OrderResponseDto> createOrder(@RequestBody OrderRequestDto request) {
        OrderResponseDto response = createOrderUseCase.execute(request);
        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    @GetMapping("/{id}")
    public ResponseEntity<OrderResponseDto> getOrder(@PathVariable UUID id) {
        OrderResponseDto response = getOrderUseCase.execute(id);
        return ResponseEntity.ok(response);
    }

    @PutMapping("/{id}/cancel")
    public ResponseEntity<OrderResponseDto> cancelOrder(@PathVariable UUID id) {
        OrderResponseDto response = cancelOrderUseCase.execute(id);
        return ResponseEntity.ok(response);
    }
}
