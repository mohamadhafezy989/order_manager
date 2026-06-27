package com.eman.order_manager.infrastructure.adapter.persistence;


import com.eman.order_manager.application.port.output.CustomerRepository;
import com.eman.order_manager.domain.model.Customer;
import com.eman.order_manager.infrastructure.adapter.persistence.repository.CustomerJpaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import java.util.Optional;
import java.util.UUID;

@Component
@RequiredArgsConstructor
public class CustomerRepositoryAdapter implements CustomerRepository {

    private final CustomerJpaRepository jpaRepository;

    @Override
    public Optional<Customer> findById(UUID id) {
        return jpaRepository.findById(id)
                .map(entity -> new Customer(
                        entity.getId(),
                        entity.getName(),
                        entity.getEmail(),
                        entity.getIsActive()
                ));
    }

    @Override
    public boolean existsById(UUID id) {
        return jpaRepository.existsById(id);
    }
}