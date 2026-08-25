package com.thalisson.bazzistore.repository;

import com.thalisson.bazzistore.model.Cliente;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ClienteRepository extends JpaRepository<Cliente, Long> { }
