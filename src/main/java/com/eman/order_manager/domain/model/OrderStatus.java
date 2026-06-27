package com.eman.order_manager.domain.model;

public enum OrderStatus {
    PENDING,    // waiting for confirm
    CONFIRMED,  // confirm
    SHIPPED,    // send customer
    DELIVERED,  // delivered
    CANCELLED   // canceled

}
