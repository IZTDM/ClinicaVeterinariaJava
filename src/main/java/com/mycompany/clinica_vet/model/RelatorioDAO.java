package com.mycompany.clinica_vet.model;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 * DAO class for managing Relatorio entities.
 */
public class RelatorioDAO extends DAO {
    private static RelatorioDAO instance;

    private RelatorioDAO() {
        getConnection();
        createTable();
    }

    
    public static RelatorioDAO getInstance() {
        return (instance == null ? (instance = new RelatorioDAO()) : instance);
    }

    
    public Relatorio create(int duracao, List<Venda> entradas, List<Consulta> saidas) {
        try {
            PreparedStatement stmt;
            stmt = DAO.getConnection().prepareStatement("INSERT INTO relatorio (duracao) VALUES (?)");
            stmt.setInt(1, duracao);
            executeUpdate(stmt);
            int lastId = lastId("relatorio", "id");

            
            

            return new Relatorio(lastId, duracao, entradas, saidas);
        } catch (SQLException ex) {
            Logger.getLogger(RelatorioDAO.class.getName()).log(Level.SEVERE, null, ex);
        }
        return null;
    }

    private Relatorio buildObject(ResultSet rs) {
        Relatorio relatorio = null;
        try {
            relatorio = new Relatorio(rs.getInt("id"), rs.getInt("duracao"), new ArrayList<>(), new ArrayList<>());
            
        } catch (SQLException e) {
            System.err.println("Exception: " + e.getMessage());
        }
        return relatorio;
    }

    
    public List<Relatorio> retrieve(String query) {
        List<Relatorio> relatorios = new ArrayList<>();
        ResultSet rs = getResultSet(query);
        try {
            while (rs.next()) {
                relatorios.add(buildObject(rs));
            }
        } catch (SQLException e) {
            System.err.println("Exception: " + e.getMessage());
        }
        return relatorios;
    }

    
    public List<Relatorio> retrieveAll() {
        return this.retrieve("SELECT * FROM relatorio");
    }

    
    public Relatorio retrieveById(int id) {
        List<Relatorio> relatorios = this.retrieve("SELECT * FROM relatorio WHERE id = " + id);
        return (relatorios.isEmpty() ? null : relatorios.get(0));
    }

    
    public void update(Relatorio relatorio) {
        try {
            PreparedStatement stmt;
            stmt = DAO.getConnection().prepareStatement("UPDATE relatorio SET duracao=? WHERE id=?");
            stmt.setInt(1, relatorio.getDuracao());
            stmt.setInt(2, relatorio.getId());
            executeUpdate(stmt);
        } catch (SQLException e) {
            System.err.println("Exception: " + e.getMessage());
        }
    }

    
    public void delete(Relatorio relatorio) {
        PreparedStatement stmt;
        try {
            stmt = DAO.getConnection().prepareStatement("DELETE FROM relatorio WHERE id = ?");
            stmt.setInt(1, relatorio.getId());
            executeUpdate(stmt);
        } catch (SQLException e) {
            System.err.println("Exception: " + e.getMessage());
        }
    }
}
