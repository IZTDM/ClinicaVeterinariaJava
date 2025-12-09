package com.mycompany.clinica_vet.model;


public class Recepcionista extends Pessoa{
    private String endereco;
    private Double salario;

    public Recepcionista(String endereco, Double salario, int id, String nome, String email, String telefone) {
        super(id, nome, email, telefone);
        this.endereco = endereco;
        this.salario = salario;
    }

    public String getEndereco() {
        return endereco;
    }

    public void setEndereco(String endereco) {
        this.endereco = endereco;
    }

    public Double getSalario() {
        return salario;
    }

    public void setSalario(Double salario) {
        this.salario = salario;
    }
    
}
