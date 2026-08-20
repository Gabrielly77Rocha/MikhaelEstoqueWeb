package com.mikhael.mikhaelestoque.repository;

import com.mikhael.mikhaelestoque.model.Produto;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProdutoRepository extends JpaRepository<Produto, Integer> {

    Optional<Produto> findByNomeIgnoreCase(String nome);
}