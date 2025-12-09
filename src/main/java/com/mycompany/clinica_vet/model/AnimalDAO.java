package com.mycompany.clinica_vet.model;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 *
 * @author Plinio Vilela
 */
public class AnimalDAO extends DAO {
    private static AnimalDAO instance;

    private AnimalDAO() {
        getConnection();
        createTable();
    }

    
    public static AnimalDAO getInstance() {
        return (instance==null?(instance = new AnimalDAO()):instance);
    }


    public Animal create(String nome, String especie, String raca, int idade, int dono_id) {
        try {
            PreparedStatement stmt;
            stmt = DAO.getConnection().prepareStatement("INSERT INTO animal ( nome, especie, raca, idade, dono_id) VALUES (?,?,?,?,?)");
            stmt.setString(1, nome);
            stmt.setString(2, especie);
            stmt.setString(3, raca);
            stmt.setInt(4, idade);
            stmt.setInt(5, dono_id);
            executeUpdate(stmt);
        } catch (SQLException ex) {
            Logger.getLogger(AnimalDAO.class.getName()).log(Level.SEVERE, null, ex);
        }
        return this.retrieveById(lastId("animal","id"));
    }
    

    private Animal buildObject(ResultSet rs) {
        Animal animal = null;
        try {
            animal = new Animal(rs.getInt("id"), rs.getString("nome"), rs.getString("especie"), rs.getString("raca"), rs.getInt("idade"), rs.getInt("dono_id"));
        } catch (SQLException e) {
            System.err.println("Exception: " + e.getMessage());
        }
        return animal;
    }

    
    public List retrieve(String query) {
        List<Animal> animais = new ArrayList();
        ResultSet rs = getResultSet(query);
        try {
            while (rs.next()) {
                animais.add(buildObject(rs));
            }
        } catch (SQLException e) {
            System.err.println("Exception: " + e.getMessage());
        }
        return animais;
    }
    
    
    public List retrieveAll() {
        return this.retrieve("SELECT * FROM animal");
    }
    
    
    public List retrieveLast(){
        return this.retrieve("SELECT * FROM animal WHERE id = " + lastId("animal","id"));
    }

    
    public Animal retrieveById(int id) {
        List<Animal> animais = this.retrieve("SELECT * FROM animal WHERE id = " + id);
        return (animais.isEmpty()?null:animais.get(0));
    }
    public List retrieveByOwnerId(int dono_id){
        return this.retrieve("SELECT * FROM animal WHERE dono_id = "+ dono_id);
    }
    
    public Animal retrieveByNameAndOwnerId(int nome, int dono_id){
        List<Animal> animais = this.retrieve("SELECT * FROM animal WHERE dono_id = "+ dono_id+" AND nome = "+ nome);
        return (animais.isEmpty()?null:animais.get(0));
    }
    public Cliente retrieveByNameOwner(int id){
        Animal animal = this.retrieveById(id);
        List<Cliente> dono = this.retrieve("SELECT * FROM cliente WHERE id = "+ animal.getDonoId());
        return (dono.isEmpty()?null:dono.get(0));
    }
    
    public void update(Animal animal) {
        try {
            PreparedStatement stmt;
            stmt = DAO.getConnection().prepareStatement("UPDATE animal SET nome=?, especie=?, raca=?, idade=?, dono_id=? WHERE id=?");
            stmt.setString(1, animal.getNome());
            stmt.setString(2, animal.getEspecie());
            stmt.setString(3, animal.getRaca());
            stmt.setInt(4, animal.getIdade());
            stmt.setInt(5, animal.getDonoId());
            stmt.setInt(6, animal.getId());
            executeUpdate(stmt);
        } catch (SQLException e) {
            System.err.println("Exception: " + e.getMessage());
        }
    }
    
    
    public void delete(Animal animal) {
        PreparedStatement stmt;
        try {
            stmt = DAO.getConnection().prepareStatement("DELETE FROM animal WHERE id = ?");
            stmt.setInt(1, animal.getId());
            executeUpdate(stmt);
        } catch (SQLException e) {
            System.err.println("Exception: " + e.getMessage());
        }
    }

}
