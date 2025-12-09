package com.mycompany.clinica_vet.model;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 * DAO class for managing Recepcionista entities.
 */
public class RecepcionistaDAO extends DAO {
    private static RecepcionistaDAO instance;

    private RecepcionistaDAO() {
        getConnection();
        createTable();
    }

   
    public static RecepcionistaDAO getInstance() {
        return (instance == null ? (instance = new RecepcionistaDAO()) : instance);
    }

   
    public Recepcionista create(String endereco, Double salario, String nome, String email, String telefone) {
        try {
            PreparedStatement stmt;
            stmt = DAO.getConnection().prepareStatement("INSERT INTO recepcionista (endereco, salario, nome, email, telefone) VALUES (?, ?, ?, ?, ?)");
            stmt.setString(1, endereco);
            stmt.setDouble(2, salario);
            stmt.setString(3, nome);
            stmt.setString(4, email);
            stmt.setString(5, telefone);
            executeUpdate(stmt);
        } catch (SQLException ex) {
            Logger.getLogger(RecepcionistaDAO.class.getName()).log(Level.SEVERE, null, ex);
        }
        return this.retrieveById(lastId("recepcionista", "id"));
    }

    private Recepcionista buildObject(ResultSet rs) {
        Recepcionista recepcionista = null;
        try {
            recepcionista = new Recepcionista(rs.getString("endereco"), rs.getDouble("salario"), 
                    rs.getInt("id"), rs.getString("nome"), rs.getString("email"), rs.getString("telefone"));
        } catch (SQLException e) { 
            System.err.println("Exception: " + e.getMessage());
        }
        return recepcionista;
    }

   
    public List<Recepcionista> retrieve(String query) {
        List<Recepcionista> recepcionistas = new ArrayList<>();
        ResultSet rs = getResultSet(query);
        try {
            while (rs.next()) {
                recepcionistas.add(buildObject(rs));
            }
        } catch (SQLException e) {
            System.err.println("Exception: " + e.getMessage());
        }
        return recepcionistas;
    }
    
   
    public List<Recepcionista> retrieveAll() {
        List<Recepcionista> mv = this.retrieve("SELECT * FROM recepcionista");
        if (mv != null) {
            mv.removeIf(m -> UsuarioDAO.getInstance().retrieveUsuarioRCId(m.getId()) == null);
        }
        return mv;

    }
    
   
    public Recepcionista retrieveById(int id) {
        List<Recepcionista> recepcionistas = this.retrieve("SELECT * FROM recepcionista WHERE id = " + id);
        return (recepcionistas.isEmpty() ? null : recepcionistas.get(0));
    }
    public Integer retrieveRecIdByEmail(String email){
        List<Recepcionista> recepcionista = this.retrieve("SELECT * FROM recepcionista WHERE email = '" + email.replace("'", "''") + "'");
        if(!recepcionista.isEmpty()){
            return recepcionista.get(0).getId();
        }else{
            return null;
        }
    }

   
    public void update(Recepcionista recepcionista) {
        try {
            PreparedStatement stmt;
            stmt = DAO.getConnection().prepareStatement("UPDATE recepcionista SET endereco=?, salario=?, nome=?, email=?, telefone=? WHERE id=?");
            stmt.setString(1, recepcionista.getEndereco());
            stmt.setDouble(2, recepcionista.getSalario());
            stmt.setString(3, recepcionista.getNome());
            stmt.setString(4, recepcionista.getEmail());
            stmt.setString(5, recepcionista.getTelefone());
            stmt.setInt(6, recepcionista.getId());
            executeUpdate(stmt);
        } catch (SQLException e) {
            System.err.println("Exception: " + e.getMessage());
        }
    }
    
   
    public void delete(Recepcionista recepcionista) {
        PreparedStatement stmt;
        try {
            stmt = DAO.getConnection().prepareStatement("DELETE FROM recepcionista WHERE id = ?");
            stmt.setInt(1, recepcionista.getId());
            executeUpdate(stmt);
        } catch (SQLException e) {
            System.err.println("Exception: " + e.getMessage());
        }
    }
}
