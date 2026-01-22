package com.order.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.order.model.JpaOrderEntity;

import java.util.UUID;

public interface SpringDataOrderRepository extends JpaRepository<JpaOrderEntity, UUID> { }
