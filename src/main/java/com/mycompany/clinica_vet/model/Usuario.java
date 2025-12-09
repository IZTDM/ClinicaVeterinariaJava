/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.clinica_vet.model;

/**
 *
 * @author danim
 */
public class Usuario {
    private String tipo;
    private String senha;
    private Integer dn_id;
    private Integer id_dono;
    
    public Usuario(String tipo, String senha,Integer  dn_id, Integer id_dono){
        this.tipo = tipo;
        this.senha = senha;
        this.dn_id = dn_id;
        this.id_dono = id_dono;
    }
    public String getTipo(){
        return this.tipo;
    }
    public String getSenha(){
        return this.senha;
    }
    public Integer getDn_id(){
        return this.dn_id;
    }
    public Integer getDonoID(){
        return this.id_dono;
    }
  
}
