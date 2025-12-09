package com.mycompany.clinica_vet.model;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

public class EstoqueDAO extends DAO {
    private static EstoqueDAO instance;

    private EstoqueDAO() {
        getConnection();
        createTable();
    }

    public static EstoqueDAO getInstance() {
        return (instance == null ? (instance = new EstoqueDAO()) : instance);
    }

    public Estoque create(List<Produto> produtos) {
        try {
            PreparedStatement stmt;
            stmt = DAO.getConnection().prepareStatement(
                "INSERT INTO estoque (produto_id) VALUES (?)"
            );
            for (Produto produto : produtos) {
                stmt.setInt(1, produto.getId());
                executeUpdate(stmt);
            }
        } catch (SQLException ex) {
            Logger.getLogger(EstoqueDAO.class.getName()).log(Level.SEVERE, null, ex);
        }
        return this.retrieveById(lastId("estoque", "id"));
    }

    private Estoque buildObject(ResultSet rs) {
        Estoque estoque = null;
        List<Produto> produtos = new ArrayList<>();
        ProdutoDAO produtoDAO = ProdutoDAO.getInstance();

        try {
            while (rs.next()) {
                int produtoId = rs.getInt("produto_id");
                Produto produto = produtoDAO.retrieveById(produtoId);
                produtos.add(produto);
            }
            estoque = new Estoque(rs.getInt("id"), produtos);
        } catch (SQLException e) {
            System.err.println("Exception: " + e.getMessage());
        }
        return estoque;
    }

    public List<Estoque> retrieve(String query) {
        List<Estoque> estoques = new ArrayList<>();
        ResultSet rs = getResultSet(query);
        try {
            while (rs.next()) {
                Estoque estoque = this.buildObject(rs);
                estoques.add(estoque);
            }
        } catch (SQLException e) {
            System.err.println("Exception: " + e.getMessage());
        }
        return estoques;
    }

    public List<Estoque> retrieveAll() {
        return this.retrieve("SELECT * FROM estoque");
    }

    public Estoque retrieveById(int id) {
        List<Estoque> estoques = this.retrieve("SELECT * FROM estoque WHERE id = " + id);
        return (estoques.isEmpty() ? null : estoques.get(0));
    }

    public void update(Estoque estoque) {
        try {
            PreparedStatement stmt;
            stmt = DAO.getConnection().prepareStatement(
                "UPDATE estoque SET produto_id = ? WHERE id = ?"
            );
            for (Produto produto : estoque.getProdutos()) {
                stmt.setInt(1, produto.getId());
                stmt.setInt(2, estoque.getId());
                executeUpdate(stmt);
            }
        } catch (SQLException e) {
            System.err.println("Exception: " + e.getMessage());
        }
    }

    public void delete(Estoque estoque) {
        try {
            PreparedStatement stmt = DAO.getConnection().prepareStatement(
                "DELETE FROM estoque WHERE id = ?"
            );
            stmt.setInt(1, estoque.getId());
            executeUpdate(stmt);
        } catch (SQLException e) {
            System.err.println("Exception: " + e.getMessage());
        }
    }
}
