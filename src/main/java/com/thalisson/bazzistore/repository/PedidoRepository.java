package com.thalisson.bazzistore.repository;

import com.thalisson.bazzistore.model.Pedido;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PedidoRepository extends JpaRepository<Pedido, Long> { }
