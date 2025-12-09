package com.mycompany.clinica_vet.model;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

public class MedicoVeterinarioDAO extends DAO {
    private static MedicoVeterinarioDAO instance;

    private MedicoVeterinarioDAO() {
        getConnection();
        createTable();
    }

    
    public static MedicoVeterinarioDAO getInstance() {
        return (instance == null ? (instance = new MedicoVeterinarioDAO()) : instance);
    }

    
    public MedicoVeterinario create(double salario, String especialidade, String nome, String email, String telefone) {
        try {
            PreparedStatement stmt = DAO.getConnection().prepareStatement("INSERT INTO veterinario (salario, especialidade, nome, email, telefone) VALUES (?, ?, ?, ?, ?)");
            stmt.setDouble(1, salario);
            stmt.setString(2, especialidade);
            stmt.setString(3, nome);
            stmt.setString(4, email);
            stmt.setString(5, telefone);
            executeUpdate(stmt);
        } catch (SQLException ex) {
            Logger.getLogger(MedicoVeterinarioDAO.class.getName()).log(Level.SEVERE, null, ex);
        }
        return this.retrieveById(lastId("veterinario", "id"));
    }

    private MedicoVeterinario buildObject(ResultSet rs) {
        MedicoVeterinario medicoVeterinario = null;
        try {
            medicoVeterinario = new MedicoVeterinario(
                rs.getDouble("salario"),
                rs.getString("especialidade"),
                rs.getInt("id"),
                rs.getString("nome"),
                rs.getString("email"),
                rs.getString("telefone")
            );
        } catch (SQLException e) {
            System.err.println("Exception: " + e.getMessage());
        }
        return medicoVeterinario;
    }

    
    public List<MedicoVeterinario> retrieve(String query) {
        List<MedicoVeterinario> medicos = new ArrayList<>();
        ResultSet rs = getResultSet(query);
        try {
            while (rs.next()) {
                medicos.add(buildObject(rs));
            }
        } catch (SQLException e) {
            System.err.println("Exception: " + e.getMessage());
        }
        return medicos;
    }

    
    public List<MedicoVeterinario> retrieveAll() {
        List<MedicoVeterinario> mv = this.retrieve("SELECT * FROM veterinario");
        if (mv != null) {
            mv.removeIf(m -> UsuarioDAO.getInstance().retrieveUsuarioMVId(m.getId()) == null);
        }
        return mv;
    }
    

    
    public List<MedicoVeterinario> retrieveLast() {
        return this.retrieve("SELECT * FROM veterinario WHERE id = " + lastId("veterinario", "id"));
    }

    
    public MedicoVeterinario retrieveById(int id) {
        List<MedicoVeterinario> medicos = this.retrieve("SELECT * FROM veterinario WHERE id = " + id);
        return (medicos.isEmpty() ? null : medicos.get(0));
    }
    public Integer retrieveVetIdByEmail(String email){
        List<MedicoVeterinario> medicos = this.retrieve("SELECT * FROM veterinario WHERE email = '" + email.replace("'", "''") + "'");
        if(!medicos.isEmpty()){
            return medicos.get(0).getId();
        }else{
            return null;
        }
    }
    
    public void update(MedicoVeterinario medico) {
        try {
            PreparedStatement stmt = DAO.getConnection().prepareStatement("UPDATE veterinario SET salario=?, especialidade=?, nome=?, email=?, telefone=? WHERE id=?");
            stmt.setDouble(1, medico.getSalario());
            stmt.setString(2, medico.getEspecialidade());
            stmt.setString(3, medico.getNome());
            stmt.setString(4, medico.getEmail());
            stmt.setString(5, medico.getTelefone());
            stmt.setInt(6, medico.getId());
            executeUpdate(stmt);
        } catch (SQLException e) {
            System.err.println("Exception: " + e.getMessage());
        }
    }

    
    public void delete(MedicoVeterinario medico) {
        try {
            PreparedStatement stmt = DAO.getConnection().prepareStatement("DELETE FROM veterinario WHERE id = ?");
            stmt.setInt(1, medico.getId());
            executeUpdate(stmt);
        } catch (SQLException e) {
            System.err.println("Exception: " + e.getMessage());
        }
    }
}
