package com.mikhael.mikhaelestoque.repository;

import com.mikhael.mikhaelestoque.model.Movimentacao;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MovimentacaoRepository
        extends JpaRepository<Movimentacao, Integer> {

    List<Movimentacao> findAllByOrderByDataHoraDesc();
}