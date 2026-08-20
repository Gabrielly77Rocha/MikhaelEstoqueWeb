package com.mikhael.mikhaelestoque.service;

import com.mikhael.mikhaelestoque.model.EstoqueResumo;
import com.mikhael.mikhaelestoque.model.Produto;
import com.mikhael.mikhaelestoque.repository.ProdutoRepository;
import java.util.ArrayList;
import java.util.List;
import org.springframework.stereotype.Service;

@Service
public class EstoqueService {

    private final ProdutoRepository produtoRepository;

    public EstoqueService(ProdutoRepository produtoRepository) {
        this.produtoRepository = produtoRepository;
    }

    public List<EstoqueResumo> listar() {

        List<Produto> produtos = produtoRepository.findAll();

        List<EstoqueResumo> estoque = new ArrayList<>();

        for (Produto produto : produtos) {

            estoque.add(new EstoqueResumo(
                    produto.getId(),
                    produto.getNome(),
                    produto.getQuantidadeEstoque()
            ));
        }

        return estoque;
    }
}