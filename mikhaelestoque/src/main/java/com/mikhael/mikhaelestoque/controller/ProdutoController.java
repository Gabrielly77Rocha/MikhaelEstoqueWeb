package com.mikhael.mikhaelestoque.controller;

import com.mikhael.mikhaelestoque.model.Produto;
import com.mikhael.mikhaelestoque.service.ProdutoService;
import java.util.List;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/produtos")
public class ProdutoController {

    private final ProdutoService produtoService;

    public ProdutoController(ProdutoService produtoService) {
        this.produtoService = produtoService;
    }

    @GetMapping
    public List<Produto> listar() {
        return produtoService.listar();
    }

    @GetMapping("/buscar")
    public ResponseEntity<?> buscar(
            @RequestParam String nome) {

        try {

            return ResponseEntity.ok(
                    produtoService.buscarPorNome(nome));

        } catch (IllegalArgumentException e) {

            return ResponseEntity.badRequest()
                    .body(e.getMessage());
        }
    }

    @PostMapping
    public ResponseEntity<?> cadastrar(
            @RequestBody ProdutoRequest request) {

        try {

            Produto produto = produtoService.cadastrar(
                    request.nome(),
                    request.preco(),
                    request.estoque()
            );

            return ResponseEntity.ok(produto);

        } catch (IllegalArgumentException e) {

            return ResponseEntity.badRequest()
                    .body(e.getMessage());
        }
    }

    public record ProdutoRequest(
            String nome,
            double preco,
            int estoque) {
    }
}