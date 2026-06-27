package com.eman.order_manager.domain.model;


import lombok.AllArgsConstructor;
import lombok.Getter;
import java.util.UUID;

@Getter
@AllArgsConstructor
public class Customer {
    private final UUID id;
    private final String name;
    private final String email;
    private final Boolean isActive;

    // check validation
    public boolean isValidForOrder() {
        return isActive != null && isActive && name != null && !name.trim().isEmpty();
    }
}
