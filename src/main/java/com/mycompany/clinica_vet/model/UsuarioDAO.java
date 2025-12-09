/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.clinica_vet.model;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

public class UsuarioDAO extends DAO {
    private static UsuarioDAO instance;

    private UsuarioDAO() {
        getConnection();
        createTable();
    }

    
    public static UsuarioDAO getInstance() {
        return (instance == null ? (instance = new UsuarioDAO()) : instance);
    }

    
    public void create(String tipo, String senha, Integer dn_id, Integer id_dono) {
        try {
            if(UsuarioDAO.getInstance().dnIdNotExiste(dn_id)){
            PreparedStatement stmt = DAO.getConnection().prepareStatement("INSERT INTO usuario (tipo, senha, dn_id, id_dono) VALUES (?, ?, ?, ?)");
            stmt.setString(1, tipo);
            stmt.setString(2, senha);
            stmt.setInt(3, dn_id);
            stmt.setInt(4, id_dono);

            executeUpdate(stmt);
            }else{
                System.out.println("dnId Já Existe");
            }
        } catch (SQLException ex) {
            Logger.getLogger(UsuarioDAO.class.getName()).log(Level.SEVERE, null, ex);
        }
    }

    private Usuario buildObject(ResultSet rs) {
        Usuario usuario = null;
        try {
            usuario = new Usuario(
                rs.getString("tipo"),
                rs.getString("senha"),
                rs.getInt("dn_id"),
                rs.getInt("id_dono")
            );
        } catch (SQLException e) {
            System.err.println("Exception: " + e.getMessage());
        }
        return usuario;
    }

    
    public List<Usuario> retrieve(String query) {
        List<Usuario> usuarios = new ArrayList<>();
        ResultSet rs = getResultSet(query);
        try {
            while (rs.next()) {
                usuarios.add(buildObject(rs));
            }
        } catch (SQLException e) {
            System.err.println("Exception: " + e.getMessage());
        }
        return usuarios;
    }

    
    public List<Usuario> retrieveAll() {
        return this.retrieve("SELECT * FROM usuario");
    }
    public boolean dnIdNotExiste(int dn_id){
        List<Usuario> usuarios = this.retrieve("SELECT * FROM usuario WHERE dn_id = "+ dn_id);
        return (usuarios.isEmpty() ? true : false);
    }
    
    public Usuario retrieveByDnId( int dn_id){
         List<Usuario> usuario = this.retrieve("SELECT * FROM usuario WHERE dn_id = "+ dn_id);
         return (usuario.isEmpty() ? null : usuario.get(0));
    }
    public Usuario retrieveUsuarioMVId(int dono_id){
        List<Usuario> usuarios = this.retrieve("SELECT * FROM usuario WHERE id_dono = "+ dono_id);
        if(usuarios == null){
            return null;
        }else{
            for(Usuario user: usuarios){
                if((user.getTipo()).equals("vet")){
                    return user;
                }
            }
        }
        return null;
    }
    public Usuario retrieveUsuarioRCId(int dono_id){
        List<Usuario> usuarios = this.retrieve("SELECT * FROM usuario WHERE id_dono = "+ dono_id);
        if(usuarios == null){
            return null;
        }else{
            for(Usuario user: usuarios){
                if((user.getTipo()).equals("rec")){
                    return user;
                }
            }
        }
        return null;
    }
    public Usuario validatePassword(int dn_id, String senha) {
    List<Usuario> usuario = this.retrieve("SELECT * FROM usuario WHERE dn_id = " + dn_id);

    if ((usuario == null || usuario.isEmpty()) && dn_id == 4200 && "ADMIN".equals(senha)) {
        UsuarioDAO.getInstance().create("ADMIN", "ADMIN", 4200, 4200);
        return this.retrieveByDnId(dn_id);
    }
    if (usuario != null && !usuario.isEmpty()) {
        if (usuario.get(0).getSenha().equals(senha)) {
            return usuario.get(0);
        }
    }
    return null;
}

    

    
    public void update(Usuario usuario) {
        try {
            PreparedStatement stmt = DAO.getConnection().prepareStatement("UPDATE usuario SET tipo=?, dn_id=? WHERE dn_id=?");
            stmt.setString(1, usuario.getTipo());
            stmt.setInt(2, usuario.getDn_id());
            stmt.setInt(3, usuario.getDn_id());
            executeUpdate(stmt);
        } catch (SQLException e) {
            System.err.println("Exception: " + e.getMessage());
        }
    }

    
    public void delete(Usuario usuario) {
        try {
            PreparedStatement stmt = DAO.getConnection().prepareStatement("DELETE FROM usuario WHERE dn_id = ?");
            stmt.setInt(1, usuario.getDn_id());
            executeUpdate(stmt);
        } catch (SQLException e) {
            System.err.println("Exception: " + e.getMessage());
        }
    }
}
