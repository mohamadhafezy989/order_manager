package com.eman.order_manager;


import com.eman.order_manager.application.port.output.OrderRepository;
import com.eman.order_manager.application.port.output.CustomerRepository;
import com.eman.order_manager.application.dto.OrderRequestDto;
import com.eman.order_manager.application.dto.OrderResponseDto;
import com.eman.order_manager.application.service.CreateOrderService;
import com.eman.order_manager.domain.model.Customer;
import com.eman.order_manager.domain.model.Order;
import com.eman.order_manager.domain.model.OrderStatus;
import com.eman.order_manager.domain.exception.DomainException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.util.Optional;
import java.util.UUID;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class CreateOrderServiceTest {

    @Mock
    private OrderRepository orderRepository;

    @Mock
    private CustomerRepository customerRepository;

    private CreateOrderService createOrderService;

    @BeforeEach
    void setUp() {
        createOrderService = new CreateOrderService(orderRepository, customerRepository);
    }

    @Test
    void shouldCreateOrderSuccessfully() {
        // Arrange
        UUID customerId = UUID.randomUUID();
        Customer customer = new Customer(customerId, "علیرضا", "alireza@email.com", true);

        OrderRequestDto request = new OrderRequestDto();
        request.setCustomerId(customerId);
        request.setTotalPrice(new BigDecimal("250000"));
        request.setDescription("سفارش تست");

        when(customerRepository.findById(customerId)).thenReturn(Optional.of(customer));

        Order savedOrder = Order.builder()
                .id(UUID.randomUUID())
                .customerId(customerId)
                .totalPrice(new BigDecimal("250000"))
                .status(OrderStatus.PENDING)
                .description("سفارش تست")
                .build();

        when(orderRepository.save(any(Order.class))).thenReturn(savedOrder);

        // Act
        OrderResponseDto response = createOrderService.execute(request);

        // Assert
        assertThat(response).isNotNull();
        assertThat(response.getCustomerId()).isEqualTo(customerId);
        assertThat(response.getStatus()).isEqualTo("PENDING");
        assertThat(response.getTotalPrice()).isEqualTo(new BigDecimal("250000"));

        verify(customerRepository).findById(customerId);
        verify(orderRepository).save(any(Order.class));
    }

    @Test
    void shouldThrowExceptionWhenCustomerNotFound() {
        // Arrange
        UUID customerId = UUID.randomUUID();
        OrderRequestDto request = new OrderRequestDto();
        request.setCustomerId(customerId);
        request.setTotalPrice(new BigDecimal("250000"));

        when(customerRepository.findById(customerId)).thenReturn(Optional.empty());

        // Act & Assert
        assertThatThrownBy(() -> createOrderService.execute(request))
                .isInstanceOf(DomainException.class)
                .hasMessage("مشتری با این شناسه وجود ندارد");
    }

    @Test
    void shouldThrowExceptionWhenCustomerIsNotActive() {
        // Arrange
        UUID customerId = UUID.randomUUID();
        Customer inactiveCustomer = new Customer(customerId, "تست", "test@email.com", false);

        OrderRequestDto request = new OrderRequestDto();
        request.setCustomerId(customerId);
        request.setTotalPrice(new BigDecimal("250000"));

        when(customerRepository.findById(customerId)).thenReturn(Optional.of(inactiveCustomer));

        // Act & Assert
        assertThatThrownBy(() -> createOrderService.execute(request))
                .isInstanceOf(DomainException.class)
                .hasMessage("مشتری فعال نیست یا اطلاعات آن کامل نمی‌باشد");
    }

    @Test
    void shouldThrowExceptionWhenTotalPriceIsZero() {
        // Arrange
        OrderRequestDto request = new OrderRequestDto();
        request.setCustomerId(UUID.randomUUID());
        request.setTotalPrice(BigDecimal.ZERO);

        // Act & Assert
        assertThatThrownBy(() -> createOrderService.execute(request))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("قیمت سفارش باید بیشتر از صفر باشد");
    }
}
