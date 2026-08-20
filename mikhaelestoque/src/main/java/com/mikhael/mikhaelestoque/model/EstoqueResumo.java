package com.mikhael.mikhaelestoque.model;

public class EstoqueResumo {

    private Integer idProduto;
    private String nomeProduto;
    private Integer saldo;

    public EstoqueResumo() {
    }

    public EstoqueResumo(Integer idProduto, String nomeProduto, Integer saldo) {
        this.idProduto = idProduto;
        this.nomeProduto = nomeProduto;
        this.saldo = saldo;
    }

    public Integer getIdProduto() {
        return idProduto;
    }

    public void setIdProduto(Integer idProduto) {
        this.idProduto = idProduto;
    }

    public String getNomeProduto() {
        return nomeProduto;
    }

    public void setNomeProduto(String nomeProduto) {
        this.nomeProduto = nomeProduto;
    }

    public Integer getSaldo() {
        return saldo;
    }

    public void setSaldo(Integer saldo) {
        this.saldo = saldo;
    }
}