package com.mycompany.clinica_vet.model;


public class Gerente extends Pessoa{
    private Double salario;
    
    public Gerente(Double salario, int id, String nome, String email, String telefone) {
        super(id, nome, email, telefone);
        this.salario = salario;
    }

    public Double getSalario() {
        return salario;
    }

    public void setSalario(Double salario) {
        this.salario = salario;
    }
}
