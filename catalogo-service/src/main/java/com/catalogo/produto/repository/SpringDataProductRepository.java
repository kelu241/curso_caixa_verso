package com.catalogo.produto.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.catalogo.produto.model.JpaProductEntity;
import java.util.UUID;

public interface SpringDataProductRepository extends JpaRepository<JpaProductEntity, UUID> { }
