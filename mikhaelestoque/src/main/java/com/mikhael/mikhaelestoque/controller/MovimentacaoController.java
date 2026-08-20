package com.mikhael.mikhaelestoque.controller;

import com.mikhael.mikhaelestoque.model.Movimentacao;
import com.mikhael.mikhaelestoque.model.Produto;
import com.mikhael.mikhaelestoque.service.MovimentacaoService;
import com.mikhael.mikhaelestoque.service.ProdutoService;
import java.util.ArrayList;
import java.util.List;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/movimentacoes")
public class MovimentacaoController {

    private final MovimentacaoService movimentacaoService;
    private final ProdutoService produtoService;

    public MovimentacaoController(
            MovimentacaoService movimentacaoService,
            ProdutoService produtoService) {

        this.movimentacaoService = movimentacaoService;
        this.produtoService = produtoService;
    }

    @GetMapping
    public List<MovimentacaoResposta> listar() {

        List<MovimentacaoResposta> resposta =
                new ArrayList<>();

        for (Movimentacao movimentacao
                : movimentacaoService.listar()) {

            String nomeProduto;

            try {

                Produto produto =
                        produtoService.listar()
                                .stream()
                                .filter(p ->
                                p.getId().equals(
                                        movimentacao.getProdutoId()))
                                .findFirst()
                                .orElse(null);

                nomeProduto = produto != null
                        ? produto.getNome()
                        : "Produto não encontrado";

            } catch (Exception e) {

                nomeProduto = "Produto não encontrado";
            }

            resposta.add(new MovimentacaoResposta(
                    movimentacao.getId(),
                    movimentacao.getTipo(),
                    nomeProduto,
                    movimentacao.getQuantidade(),
                    movimentacao.getDataHora()
            ));
        }

        return resposta;
    }

    @PostMapping
    public ResponseEntity<?> registrar(
            @RequestBody MovimentacaoRequest request) {

        try {

            Movimentacao movimentacao =
                    movimentacaoService.registrar(
                            request.tipo(),
                            request.produto(),
                            request.quantidade()
                    );

            return ResponseEntity.ok(movimentacao);

        } catch (IllegalArgumentException e) {

            return ResponseEntity.badRequest()
                    .body(e.getMessage());
        }
    }

    public record MovimentacaoRequest(
            String tipo,
            String produto,
            int quantidade) {
    }

    public record MovimentacaoResposta(
            Integer id,
            String tipo,
            String produto,
            int quantidade,
            java.time.LocalDateTime dataHora) {
    }
}