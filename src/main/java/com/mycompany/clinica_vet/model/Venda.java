/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.clinica_vet.model;

import java.time.LocalDateTime;
import java.util.List;

public class Venda {
    private int id;
    private LocalDateTime dataHora;
    private double valorTotal;
    private List<Produto> produtos; // Lista de produtos comprados

    // Construtor
    public Venda(int id, LocalDateTime dataHora, double valorTotal, List<Produto> produtos) {
        this.id = id;
        this.dataHora = dataHora;
        this.valorTotal = valorTotal;
        this.produtos = produtos;
    }

    // Getters e Setters
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public LocalDateTime getDataHora() {
        return dataHora;
    }

    public void setDataHora(LocalDateTime dataHora) {
        this.dataHora = dataHora;
    }

    public double getValorTotal() {
        return valorTotal;
    }

    public void setValorTotal(double valorTotal) {
        this.valorTotal = valorTotal;
    }

    public List<Produto> getProdutos() {
        return produtos;
    }

    public void setProdutos(List<Produto> produtos) {
        this.produtos = produtos;
    }
}

