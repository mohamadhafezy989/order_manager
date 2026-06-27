package com.eman.order_manager.application.port.output;

import com.eman.order_manager.domain.model.Customer;
import java.util.Optional;
import java.util.UUID;

public interface CustomerRepository {
    Optional<Customer> findById(UUID id);
    boolean existsById(UUID id);
}
