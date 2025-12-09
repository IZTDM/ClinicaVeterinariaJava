package com.mycompany.clinica_vet.model;

import java.util.List;

public class Estoque {
    private int id;
    private List<Produto> produtos;

    public Estoque(int id, List<Produto> produtos) {
        this.id = id;
        this.produtos = produtos;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public List<Produto> getProdutos() {
        return produtos;
    }

    public void setProdutos(List<Produto> produtos) {
        this.produtos = produtos;
    }
    
    
}
