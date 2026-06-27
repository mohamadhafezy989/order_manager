package com.eman.order_manager.domain.model;


import com.eman.order_manager.domain.exception.DomainException;
import lombok.Builder;
import lombok.Getter;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

@Getter
@Builder
public class Order {
    private final UUID id;
    private final UUID customerId;
    private final BigDecimal totalPrice;
    private final OrderStatus status;
    private final LocalDateTime createdAt;
    private final String description;

    // calculated final price
    public BigDecimal calculateFinalPrice(BigDecimal discountPercent) {
        if (discountPercent == null) {
            return totalPrice;
        }
        if (discountPercent.compareTo(BigDecimal.ZERO) < 0 ||
                discountPercent.compareTo(new BigDecimal("100")) > 0) {
            throw new DomainException("درصد تخفیف باید بین 0 تا 100 باشد");
        }
        BigDecimal discountAmount = totalPrice.multiply(discountPercent.divide(new BigDecimal("100")));
        return totalPrice.subtract(discountAmount);
    }

    // canceled order
    public Order cancel() {
        if (this.status == OrderStatus.SHIPPED || this.status == OrderStatus.DELIVERED) {
            throw new DomainException("سفارش ارسال شده یا تحویل داده شده قابل لغو نیست");
        }
        return Order.builder()
                .id(this.id)
                .customerId(this.customerId)
                .totalPrice(this.totalPrice)
                .status(OrderStatus.CANCELLED)
                .createdAt(this.createdAt)
                .description(this.description)
                .build();
    }

    // confirm order
    public Order confirm() {
        if (this.status != OrderStatus.PENDING) {
            throw new DomainException("فقط سفارش‌های در انتظار تایید قابل تایید هستند");
        }
        return Order.builder()
                .id(this.id)
                .customerId(this.customerId)
                .totalPrice(this.totalPrice)
                .status(OrderStatus.CONFIRMED)
                .createdAt(this.createdAt)
                .description(this.description)
                .build();
    }
}

