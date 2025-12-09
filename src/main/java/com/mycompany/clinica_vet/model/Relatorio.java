package com.mycompany.clinica_vet.model;
import java.util.List;

public class Relatorio {
    private int id;
    private int duracao;
    private List<Venda> entradas;
    private List<Consulta> saidas;

    public Relatorio(int id, int duracao, List<Venda> entradas, List<Consulta> saidas) {
        this.id = id;
        this.duracao = duracao;
        this.entradas = entradas;
        this.saidas = saidas;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getDuracao() {
        return duracao;
    }

    public void setDuracao(int duracao) {
        this.duracao = duracao;
    }

    public List<Venda> getEntradas() {
        return entradas;
    }

    public void setEntradas(List<Venda> entradas) {
        this.entradas = entradas;
    }

    public List<Consulta> getSaidas() {
        return saidas;
    }

    public void setSaidas(List<Consulta> saidas) {
        this.saidas = saidas;
    }
    
    
}
