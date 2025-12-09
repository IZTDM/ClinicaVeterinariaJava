package com.mycompany.clinica_vet.model;

import java.sql.*;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

public class ConsultaDAO extends DAO {
    private static ConsultaDAO instance;

    private ConsultaDAO() {
        getConnection();
        createTable();
    }

    
    public static ConsultaDAO getInstance() {
        return (instance == null ? (instance = new ConsultaDAO()) : instance);
    }

    
    public Consulta create(LocalDateTime dataHora, String diagnostico, int animalId, int veterinarioId, Double preco) {
        try {
            PreparedStatement stmt;
            stmt = DAO.getConnection().prepareStatement(
    "INSERT INTO consulta (data, diagnostico, id_animal, id_vet, preco) VALUES (?, ?, ?, ?, ?)"
);

            stmt.setTimestamp(1, Timestamp.valueOf(dataHora)); 
            stmt.setString(2, diagnostico);
            stmt.setInt(3, animalId);
            stmt.setInt(4, veterinarioId);
            stmt.setDouble(5, preco);
            executeUpdate(stmt);
        } catch (SQLException ex) {
            Logger.getLogger(ConsultaDAO.class.getName()).log(Level.SEVERE, null, ex);
        }
        return this.retrieveById(lastId("consulta", "id"));
    }

    private Consulta buildObject(ResultSet rs) {
        Consulta consulta = null;
        try {
            consulta = new Consulta(
                rs.getInt("id"),
                rs.getTimestamp("data").toLocalDateTime(), 
                rs.getString("diagnostico"),
                rs.getInt("id_animal"),
                rs.getDouble("preco"),
                rs.getInt("id_vet")
            );
        } catch (SQLException e) {
            System.err.println("Exception: " + e.getMessage());
        }
        return consulta;
    }

    
    public List<Consulta> retrieve(String query) {
        List<Consulta> consultas = new ArrayList<>();
        ResultSet rs = getResultSet(query);
        try {
            while (rs.next()) {
                consultas.add(buildObject(rs));
            }
        } catch (SQLException e) {
            System.err.println("Exception: " + e.getMessage());
        }
        return consultas;
    }

    
    public List<Consulta> retrieveAll() {
        return this.retrieve("SELECT * FROM consulta ORDER BY data");
    }

    
    public List<Consulta> retrieveLast() {
        return this.retrieve("SELECT * FROM consulta WHERE id = " + lastId("consulta", "id"));
    }

    
    public Consulta retrieveById(int id) {
        List<Consulta> consultas = this.retrieve("SELECT * FROM consulta WHERE id = " + id);
        return (consultas.isEmpty() ? null : consultas.get(0));
    }
    public List<Consulta> retrieveByAnimalId(int id) {
        List<Consulta> consultas = this.retrieve("SELECT * FROM consulta WHERE id_animal = " + id);
        return (consultas.isEmpty() ? null : consultas);
    }
    
    public List<Consulta> retrieveBySimilarDate(String dataHora) {
        return this.retrieve("SELECT * FROM consulta WHERE data LIKE '%" + dataHora + "%'");
    }
    public String retrieveDiagnostico(Integer consultaId){
        return this.retrieve("SELECT * FROM consulta WHERE id = "+consultaId).get(0).getDiagnostico();
    }
    public String retrieveDate(Integer consultaId){
        return this.retrieve("SELECT * FROM consulta WHERE id = "+consultaId).get(0).getDataHora().format(DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm"));
    }
    public List<Consulta> retrieveConsultaD(String diagnostico){
        String query = "SELECT * FROM consulta WHERE diagnostico = '" + diagnostico + "' ORDER BY data";
        return this.retrieve(query);
    }
    public List<Consulta> retrieveFeitas(){
        String query = "SELECT * FROM consulta WHERE diagnostico != 'Consulta ainda nao realizada' ORDER BY data";
        return this.retrieve(query);
    }
    public void update(Consulta consulta) {
        try {
            PreparedStatement stmt;
            stmt = DAO.getConnection().prepareStatement(
                "UPDATE consulta SET data = ?, diagnostico = ?, animalId = ?, veterinario_id = ?, preco = ? WHERE id = ?"
            );
            stmt.setTimestamp(1, Timestamp.valueOf(consulta.getDataHora())); 
            stmt.setString(2, consulta.getDiagnostico());
            stmt.setInt(3, consulta.getAnimalId());
            stmt.setInt(4, consulta.getVeterinarioId());
            stmt.setDouble(5, consulta.getValor());
            stmt.setInt(6, consulta.getId());
            executeUpdate(stmt);
        } catch (SQLException e) {
            System.err.println("Exception: " + e.getMessage());
        }
    }
    public void updateDiagnostico(int consultaId, String diagnostico){
        try{
            PreparedStatement stmt;
            stmt = DAO.getConnection().prepareStatement("UPDATE consulta SET diagnostico = ? WHERE id = ?");
            stmt.setString(1, diagnostico);
            stmt.setInt(2, consultaId);

            executeUpdate(stmt);
        }catch(SQLException e){
            System.err.println("Exception: " + e.getMessage());
        }
    }

    
    public void delete(Consulta consulta) {
        try {
            PreparedStatement stmt = DAO.getConnection().prepareStatement("DELETE FROM consulta WHERE id = ?");
            stmt.setInt(1, consulta.getId());
            executeUpdate(stmt);
        } catch (SQLException e) {
            System.err.println("Exception: " + e.getMessage());
        }
    }
}
