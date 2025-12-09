package com.mycompany.clinica_vet.model;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

public class GerenteDAO extends DAO {
    private static GerenteDAO instance;

    private GerenteDAO() {
        getConnection();
        createTable();
    }

    
    public static GerenteDAO getInstance() {
        return (instance == null ? (instance = new GerenteDAO()) : instance);
    }

    
    public Gerente create(Double salario, String nome, String email, String telefone) {
        try {
            PreparedStatement stmt = DAO.getConnection().prepareStatement("INSERT INTO gerente (salario, nome, email, telefone) VALUES (?, ?, ?, ?)");
            stmt.setDouble(1, salario);
            stmt.setString(2, nome);
            stmt.setString(3, email);
            stmt.setString(4, telefone);
            executeUpdate(stmt);
        } catch (SQLException ex) {
            Logger.getLogger(GerenteDAO.class.getName()).log(Level.SEVERE, null, ex);
        }
        return this.retrieveById(lastId("gerente", "id"));
    }

    private Gerente buildObject(ResultSet rs) {
        Gerente gerente = null;
        try {
            gerente = new Gerente(
                rs.getDouble("salario"),
                rs.getInt("id"),
                rs.getString("nome"),
                rs.getString("email"),
                rs.getString("telefone")
            );
        } catch (SQLException e) {
            System.err.println("Exception: " + e.getMessage());
        }
        return gerente;
    }

    
    public List<Gerente> retrieve(String query) {
        List<Gerente> gerentes = new ArrayList<>();
        ResultSet rs = getResultSet(query);
        try {
            while (rs.next()) {
                gerentes.add(buildObject(rs));
            }
        } catch (SQLException e) {
            System.err.println("Exception: " + e.getMessage());
        }
        return gerentes;
    }

    
    public List<Gerente> retrieveAll() {
        return this.retrieve("SELECT * FROM gerente");
    }

    
    public List<Gerente> retrieveLast() {
        return this.retrieve("SELECT * FROM gerente WHERE id = " + lastId("gerente", "id"));
    }

    
    public Gerente retrieveById(int id) {
        List<Gerente> gerentes = this.retrieve("SELECT * FROM gerente WHERE id = " + id);
        return (gerentes.isEmpty() ? null : gerentes.get(0));
    }

    
    public void update(Gerente gerente) {
        try {
            PreparedStatement stmt = DAO.getConnection().prepareStatement("UPDATE gerente SET salario=?, nome=?, email=?, telefone=? WHERE id=?");
            stmt.setDouble(1, gerente.getSalario());
            stmt.setString(2, gerente.getNome());
            stmt.setString(3, gerente.getEmail());
            stmt.setString(4, gerente.getTelefone());
            stmt.setInt(5, gerente.getId());
            executeUpdate(stmt);
        } catch (SQLException e) {
            System.err.println("Exception: " + e.getMessage());
        }
    }

    
    public void delete(Gerente gerente) {
        try {
            PreparedStatement stmt = DAO.getConnection().prepareStatement("DELETE FROM gerente WHERE id = ?");
            stmt.setInt(1, gerente.getId());
            executeUpdate(stmt);
        } catch (SQLException e) {
            System.err.println("Exception: " + e.getMessage());
        }
    }
}
