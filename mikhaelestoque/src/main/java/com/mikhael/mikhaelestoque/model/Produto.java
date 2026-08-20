package com.mikhael.mikhaelestoque.model;

import jakarta.persistence.*;

@Entity
@Table(name = "produto")
public class Produto {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_produto")
    private Integer id;

    @Column(name = "nome_item", nullable = false)
    private String nome;

    private double peso;

    private double volume;

    private boolean fragil;

    @Column(name = "tempo_armazenagem")
    private int tempoArmazenagem;

    @Column(name = "valor_final")
    private double valorFinal;

    @Column(name = "cliente_id")
    private Integer clienteId;

    @Column(name = "quantidade_estoque")
    private Integer quantidadeEstoque = 0;

    public Produto() {
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public double getPeso() {
        return peso;
    }

    public void setPeso(double peso) {
        this.peso = peso;
    }

    public double getVolume() {
        return volume;
    }

    public void setVolume(double volume) {
        this.volume = volume;
    }

    public boolean isFragil() {
        return fragil;
    }

    public void setFragil(boolean fragil) {
        this.fragil = fragil;
    }

    public int getTempoArmazenagem() {
        return tempoArmazenagem;
    }

    public void setTempoArmazenagem(int tempoArmazenagem) {
        this.tempoArmazenagem = tempoArmazenagem;
    }

    public double getValorFinal() {
        return valorFinal;
    }

    public void setValorFinal(double valorFinal) {
        this.valorFinal = valorFinal;
    }

    public Integer getClienteId() {
        return clienteId;
    }

    public void setClienteId(Integer clienteId) {
        this.clienteId = clienteId;
    }

    public Integer getQuantidadeEstoque() {
        return quantidadeEstoque == null ? 0 : quantidadeEstoque;
    }

    public void setQuantidadeEstoque(Integer quantidadeEstoque) {
        this.quantidadeEstoque = quantidadeEstoque;
    }
}