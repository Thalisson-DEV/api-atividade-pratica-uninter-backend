package com.thalisson.bazzistore.repository;

import com.thalisson.bazzistore.model.Produto;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProdutoRepository extends JpaRepository<Produto, Long> { }
