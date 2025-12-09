package com.mycompany.clinica_vet.model;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.time.LocalDateTime;

public class VendaDAO extends DAO {

    
    public void inserirVenda(Venda venda) throws SQLException {
        String sql = "INSERT INTO venda(dataHora, valorTotal) VALUES (?, ?)";
        PreparedStatement stmt = getConnection().prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);
        stmt.setTimestamp(1, Timestamp.valueOf(venda.getDataHora()));
        stmt.setDouble(2, venda.getValorTotal());
        stmt.executeUpdate();

        
        try (ResultSet generatedKeys = stmt.getGeneratedKeys()) {
            if (generatedKeys.next()) {
                int vendaId = generatedKeys.getInt(1);
                
                for (Produto produto : venda.getProdutos()) {
                    inserirVendaProduto(vendaId, produto);
                }
            }
        }
    }

    
    private void inserirVendaProduto(int vendaId, Produto produto) throws SQLException {
        String sql = "INSERT INTO venda_produto(venda_id, produto_id, quantidade) VALUES (?, ?, ?)";
        PreparedStatement stmt = getConnection().prepareStatement(sql);
        stmt.setInt(1, vendaId);
        stmt.setInt(2, produto.getId());
        stmt.setInt(3, 1); 
        stmt.executeUpdate();
    }

    
    public Venda buscarVendaPorId(int id) throws SQLException {
        String sql = "SELECT * FROM venda WHERE id = ?";
        PreparedStatement stmt = getConnection().prepareStatement(sql);
        stmt.setInt(1, id);
        ResultSet rs = stmt.executeQuery();

        if (rs.next()) {
            LocalDateTime dataHora = rs.getTimestamp("dataHora").toLocalDateTime();
            double valorTotal = rs.getDouble("valorTotal");
            List<Produto> produtos = buscarProdutosPorVendaId(id);
            return new Venda(id, dataHora, valorTotal, produtos);
        }
        return null; 
    }

    
    private List<Produto> buscarProdutosPorVendaId(int vendaId) throws SQLException {
        List<Produto> produtos = new ArrayList<>();
        String sql = "SELECT p.id, p.nome, p.descricao, p.preco FROM venda_produto vp "
                   + "JOIN produto p ON vp.produto_id = p.id WHERE vp.venda_id = ?";
        PreparedStatement stmt = getConnection().prepareStatement(sql);
        stmt.setInt(1, vendaId);
        ResultSet rs = stmt.executeQuery();

        while (rs.next()) {
            int produtoId = rs.getInt("id");
            String nome = rs.getString("nome");
            String descricao = rs.getString("descricao");
            double preco = rs.getDouble("preco");
            produtos.add(new Produto(produtoId, nome, descricao, preco, 0)); 
        }
        return produtos;
    }

    
    public void atualizarVenda(Venda venda) throws SQLException {
        String sql = "UPDATE venda SET dataHora = ?, valorTotal = ? WHERE id = ?";
        PreparedStatement stmt = getConnection().prepareStatement(sql);
        stmt.setTimestamp(1, Timestamp.valueOf(venda.getDataHora()));
        stmt.setDouble(2, venda.getValorTotal());
        stmt.setInt(3, venda.getId());
        stmt.executeUpdate();
    }

    
    public void deletarVenda(int id) throws SQLException {
        String sql = "DELETE FROM venda WHERE id = ?";
        PreparedStatement stmt = getConnection().prepareStatement(sql);
        stmt.setInt(1, id);
        stmt.executeUpdate();
    }

    
    public List<Venda> listarVendas() throws SQLException {
        List<Venda> vendas = new ArrayList<>();
        String sql = "SELECT * FROM venda";
        Statement stmt = getConnection().createStatement();
        ResultSet rs = stmt.executeQuery(sql);

        while (rs.next()) {
            int vendaId = rs.getInt("id");
            LocalDateTime dataHora = rs.getTimestamp("dataHora").toLocalDateTime();
            double valorTotal = rs.getDouble("valorTotal");
            List<Produto> produtos = buscarProdutosPorVendaId(vendaId);
            vendas.add(new Venda(vendaId, dataHora, valorTotal, produtos));
        }
        return vendas;
    }
}
