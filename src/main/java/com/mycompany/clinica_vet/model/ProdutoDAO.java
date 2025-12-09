
package com.mycompany.clinica_vet.model;


import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

public class ProdutoDAO extends DAO {
    private static ProdutoDAO instance;

    private ProdutoDAO() {
        getConnection();
        createTable();
    }

    
    public static ProdutoDAO getInstance() {
        return (instance == null ? (instance = new ProdutoDAO()) : instance);
    }

    
    public Produto create(String nome, String descricao, Double preco, int quantidadeEmEstoque) {
        try {
            PreparedStatement stmt = DAO.getConnection().prepareStatement(
                "INSERT INTO produto (nome, descricao, preco, quantidadeEmEstoque) VALUES (?, ?, ?, ?)"
            );
            stmt.setString(1, nome);
            stmt.setString(2, descricao);
            stmt.setDouble(3, preco);
            stmt.setInt(4, quantidadeEmEstoque);
            executeUpdate(stmt);
        } catch (SQLException ex) {
            Logger.getLogger(ProdutoDAO.class.getName()).log(Level.SEVERE, null, ex);
        }
        return this.retrieveById(lastId("produto", "id"));
    }

    private Produto buildObject(ResultSet rs) {
        Produto produto = null;
        try {
            produto = new Produto(
                rs.getInt("id"),
                rs.getString("nome"),
                rs.getString("descricao"),
                rs.getDouble("preco"),
                rs.getInt("quantidadeEmEstoque")
            );
        } catch (SQLException e) {
            System.err.println("Exception: " + e.getMessage());
        }
        return produto;
    }

    
    public List<Produto> retrieve(String query) {
        List<Produto> produtos = new ArrayList<>();
        ResultSet rs = getResultSet(query);
        try {
            while (rs.next()) {
                produtos.add(buildObject(rs));
            }
        } catch (SQLException e) {
            System.err.println("Exception: " + e.getMessage());
        }
        return produtos;
    }

    
    public List<Produto> retrieveAll() {
        return this.retrieve("SELECT * FROM produto");
    }

    
    public List<Produto> retrieveLast() {
        return this.retrieve("SELECT * FROM produto WHERE id = " + lastId("produto", "id"));
    }

    
    public Produto retrieveById(int id) {
        List<Produto> produtos = this.retrieve("SELECT * FROM produto WHERE id = " + id);
        return (produtos.isEmpty() ? null : produtos.get(0));
    }

    
    public void update(Produto produto) {
        try {
            PreparedStatement stmt = DAO.getConnection().prepareStatement(
                "UPDATE produto SET nome = ?, descricao = ?, preco = ?, quantidadeEmEstoque = ? WHERE id = ?"
            );
            stmt.setString(1, produto.getNome());
            stmt.setString(2, produto.getDescricao());
            stmt.setDouble(3, produto.getPreco());
            stmt.setInt(4, produto.getQuantidadeEmEstoque());
            stmt.setInt(5, produto.getId());
            executeUpdate(stmt);
        } catch (SQLException e) {
            System.err.println("Exception: " + e.getMessage());
        }
    }

    
    public void delete(Produto produto) {
        try {
            PreparedStatement stmt = DAO.getConnection().prepareStatement("DELETE FROM produto WHERE id = ?");
            stmt.setInt(1, produto.getId());
            executeUpdate(stmt);
        } catch (SQLException e) {
            System.err.println("Exception: " + e.getMessage());
        }
    }
}