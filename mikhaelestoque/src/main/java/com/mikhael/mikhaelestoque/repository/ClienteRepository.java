package com.mikhael.mikhaelestoque.repository;

import com.mikhael.mikhaelestoque.model.Cliente;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ClienteRepository extends JpaRepository<Cliente, Integer> {

    Cliente findTopByOrderByIdAsc();
}