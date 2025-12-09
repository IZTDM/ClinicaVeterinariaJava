package com.mycompany.clinica_vet.model;

public class Pessoa {
    private int id;
    private String nome;
    private String email;
    private String telefone;

    public int getId() {
        return id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getTelefone() {
        return telefone;
    }

    public void setTelefone(String telefone) {
        this.telefone = telefone;
    }
    
    Pessoa(int id, String nome, String email,String telefone){
        this.id = id;
        this.nome = nome;
        this.email  = email;
        this.telefone = telefone;
    };
}
