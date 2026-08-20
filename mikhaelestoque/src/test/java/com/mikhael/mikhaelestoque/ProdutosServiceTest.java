package com.mikhael.mikhaelestoque.service;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertThrows;

class ProdutoServiceTest {

    @Test
    void deveImpedirPrecoMenorOuIgualAZero() {

        ProdutoService produtoService =
                new ProdutoService(null, null);

        assertThrows(
                IllegalArgumentException.class,
                () -> produtoService.validarPreco(0)
        );
    }
}