package com.mikhael.mikhaelestoque.service;

import com.mikhael.mikhaelestoque.model.Movimentacao;
import com.mikhael.mikhaelestoque.model.Produto;
import com.mikhael.mikhaelestoque.repository.MovimentacaoRepository;
import com.mikhael.mikhaelestoque.repository.ProdutoRepository;
import java.time.LocalDateTime;
import java.util.List;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class MovimentacaoService {

    private final MovimentacaoRepository movimentacaoRepository;
    private final ProdutoRepository produtoRepository;

    public MovimentacaoService(
            MovimentacaoRepository movimentacaoRepository,
            ProdutoRepository produtoRepository) {

        this.movimentacaoRepository = movimentacaoRepository;
        this.produtoRepository = produtoRepository;
    }

    @Transactional
    public Movimentacao registrar(
            String tipo,
            String nomeProduto,
            int quantidade) {

        if (tipo == null
                || (!tipo.equalsIgnoreCase("ENTRADA")
                && !tipo.equalsIgnoreCase("SAÍDA")
                && !tipo.equalsIgnoreCase("SAIDA"))) {

            throw new IllegalArgumentException(
                    "Tipo deve ser ENTRADA ou SAÍDA.");
        }

        if (quantidade <= 0) {
            throw new IllegalArgumentException(
                    "Quantidade deve ser maior que zero.");
        }

        Produto produto = produtoRepository
                .findByNomeIgnoreCase(nomeProduto)
                .orElseThrow(() ->
                new IllegalArgumentException(
                        "Produto não encontrado."));
        
        int estoqueAtual = produto.getQuantidadeEstoque();

        if (tipo.equalsIgnoreCase("SAÍDA")
                || tipo.equalsIgnoreCase("SAIDA")) {

            if (quantidade > estoqueAtual) {
                throw new IllegalArgumentException(
                        "Estoque insuficiente.");
            }

            produto.setQuantidadeEstoque(
                    estoqueAtual - quantidade);

        } else {

            produto.setQuantidadeEstoque(
                    estoqueAtual + quantidade);
        }

        produtoRepository.save(produto);

        Movimentacao movimentacao = new Movimentacao();

        movimentacao.setTipo(
                tipo.equalsIgnoreCase("ENTRADA")
                        ? "ENTRADA"
                        : "SAIDA");

        movimentacao.setQuantidade(quantidade);
        movimentacao.setProdutoId(produto.getId());
        movimentacao.setDataHora(LocalDateTime.now());

        /*
         * O projeto desktop original utiliza usuário e localização.
         * Usamos os registros padrão de ID 1.
         */
        movimentacao.setUsuarioId(1);
        movimentacao.setLocalizacaoId(1);

        movimentacao.setJustificativa("Movimentação Web");
        movimentacao.setObservacoes(
                "Registrada pelo sistema web");

        return movimentacaoRepository.save(movimentacao);
    }

    public List<Movimentacao> listar() {
        return movimentacaoRepository
                .findAllByOrderByDataHoraDesc();
    }
}