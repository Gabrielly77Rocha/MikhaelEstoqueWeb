package com.mikhael.mikhaelestoque.service;

import com.mikhael.mikhaelestoque.model.Cliente;
import com.mikhael.mikhaelestoque.model.Produto;
import com.mikhael.mikhaelestoque.repository.ClienteRepository;
import com.mikhael.mikhaelestoque.repository.ProdutoRepository;
import java.util.List;
import org.springframework.stereotype.Service;

@Service
public class ProdutoService {

    private final ProdutoRepository produtoRepository;
    private final ClienteRepository clienteRepository;

    public ProdutoService(
            ProdutoRepository produtoRepository,
            ClienteRepository clienteRepository) {

        this.produtoRepository = produtoRepository;
        this.clienteRepository = clienteRepository;
    }

    public Produto cadastrar(
            String nome,
            double preco,
            int quantidade) {

        if (nome == null || nome.trim().isEmpty()) {
            throw new IllegalArgumentException(
                    "Nome do produto é obrigatório.");
        }

        validarPreco(preco);

        if (quantidade < 0) {
            throw new IllegalArgumentException(
                    "A quantidade não pode ser negativa.");
        }

        Cliente cliente = clienteRepository.findTopByOrderByIdAsc();

        if (cliente == null) {
            throw new IllegalArgumentException(
                    "Cadastre ao menos um cliente antes de cadastrar produtos.");
        }

        Produto produto = new Produto();

        produto.setNome(nome);
        produto.setValorFinal(preco);
        produto.setQuantidadeEstoque(quantidade);

        // Valores padrão necessários devido à estrutura
        // original do projeto desktop.
        produto.setPeso(1);
        produto.setVolume(1);
        produto.setFragil(false);
        produto.setTempoArmazenagem(0);
        produto.setClienteId(cliente.getId());

        return produtoRepository.save(produto);
    }

    public void validarPreco(double preco) {

        if (preco <= 0) {
            throw new IllegalArgumentException(
                    "O preço deve ser maior que zero.");
        }
    }

    public List<Produto> listar() {
        return produtoRepository.findAll();
    }

    public Produto buscarPorNome(String nome) {

        return produtoRepository
                .findByNomeIgnoreCase(nome)
                .orElseThrow(() ->
                new IllegalArgumentException(
                        "Produto não encontrado."));
    }
}