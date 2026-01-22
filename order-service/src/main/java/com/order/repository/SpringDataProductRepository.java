package com.order.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.order.model.JpaProductEntity;

import java.util.UUID;

public interface SpringDataProductRepository extends JpaRepository<JpaProductEntity, UUID> { }
