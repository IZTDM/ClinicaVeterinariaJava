package com.mycompany.clinica_vet.model;

public class MedicoVeterinario extends Pessoa{
    private double salario;
    private String especialidade;

    public MedicoVeterinario(double salario, String especialidade, int id, String nome, String email, String telefone) {
        super(id, nome, email, telefone);
        this.salario = salario;
        this.especialidade = especialidade;
    }

    public double getSalario() {
        return salario;
    }

    public void setSalario(double salario) {
        this.salario = salario;
    }

    public String getEspecialidade() {
        return especialidade;
    }

    public void setEspecialidade(String especialidade) {
        this.especialidade = especialidade;
    }
    
}
