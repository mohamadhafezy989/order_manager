package com.eman.order_manager.infrastructure.adapter.persistence.repository;

import com.eman.order_manager.infrastructure.adapter.persistence.entity.CustomerJpaEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.UUID;

public interface CustomerJpaRepository extends JpaRepository<CustomerJpaEntity, UUID> {
}
