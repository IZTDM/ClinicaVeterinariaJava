package com.mycompany.clinica_vet.model;

import java.util.List;

public class Cliente extends Pessoa{
    private String endereco;

    public String getEndereco() {
        return endereco;
    }

    public void setEndereco(String endereco) {
        this.endereco = endereco;
    }



    public Cliente( int id,String nome, String endereco,  String email, String telefone) {
        super(id, nome, email, telefone);
        this.endereco = endereco;
    }
}
