package com.mycompany.clinica_vet.model;

import java.sql.*;

import java.text.SimpleDateFormat;
import java.util.logging.Level;
import java.util.logging.Logger;

public abstract class DAO {

    public static final String DBURL = "jdbc:mysql://localhost:3306/nome_do_banco";
    public static final String USER = "root";  // ou o usuário do MySQL
    public static final String PASSWORD = "sua_senha";

    private static Connection con = getConnection();
    protected static SimpleDateFormat dateFormat = new SimpleDateFormat("dd/MM/yyyy");

    public static Connection getConnection() {
    Connection con = null;
    try {
        // db parameters
        Class.forName("org.h2.Driver");
    } catch (ClassNotFoundException ex) {
        System.out.println("Driver não encontrado");
    }
    try {
        String url = "jdbc:h2:file:C:/Users/SeuUsuario/vet2024"; // Caminho atualizado
        con = DriverManager.getConnection(url, "sa", ""); // Credenciais do H2
        System.out.println("Conexão com o H2 estabelecida.");
    } catch (SQLException e) {
        System.out.println(e.getMessage());
    }
    return con;
}


    /**
     * @param args the command line arguments
     */

    protected ResultSet getResultSet(String query) {
        Statement s;
        ResultSet rs = null;
        try {
            s = (Statement) con.createStatement();
            rs = s.executeQuery(query);
        } catch (SQLException e) {
            System.err.println("Exception: " + e.getMessage());
        }
        return rs;
    }

    protected int executeUpdate(PreparedStatement queryStatement) throws SQLException {
        return queryStatement.executeUpdate();
    }

    protected int lastId(String tableName, String primaryKey) {
        Statement s;
        int lastId = -1;
        try {
            s = (Statement) con.createStatement();
            ResultSet rs = s.executeQuery("SELECT MAX(" + primaryKey + ") AS id FROM " + tableName);
            if (rs.next()) {
                lastId = rs.getInt("id");
            }
        } catch (SQLException e) {
            System.err.println("Exception: " + e.getMessage());
        }
        return lastId;
    }

    public static void terminar() {
        try {
            (DAO.getConnection()).close();
        } catch (SQLException e) {
            System.err.println("Exception: " + e.getMessage());
        }
    }

    protected final boolean createTable() {
        try {
            PreparedStatement stmt;

            stmt = DAO.getConnection().prepareStatement("CREATE TABLE IF NOT EXISTS cliente( \n"
                    + "id INTEGER PRIMARY KEY AUTO_INCREMENT, \n"
                    + "nome VARCHAR, \n"
                    + "email VARCHAR, \n"
                    + "telefone VARCHAR, \n"
                    + "endereco VARCHAR); \n");
            executeUpdate(stmt);

            stmt = DAO.getConnection().prepareStatement("CREATE TABLE IF NOT EXISTS animal( \n"
                    + "id INTEGER PRIMARY KEY AUTO_INCREMENT, \n"
                    + "nome VARCHAR, \n"
                    + "especie VARCHAR, \n"
                    + "raca VARCHAR, \n"
                    + "idade INTEGER, \n"
                    + "dono_id INTEGER, \n"
                    + "FOREIGN KEY(dono_id) REFERENCES cliente(id) ON DELETE CASCADE); \n");
            executeUpdate(stmt);

            stmt = DAO.getConnection().prepareStatement("CREATE TABLE IF NOT EXISTS veterinario( \n"
                    + "id INTEGER PRIMARY KEY AUTO_INCREMENT, \n"
                    + "nome VARCHAR, \n"
                    + "email VARCHAR, \n"
                    + "telefone VARCHAR, \n"
                    + "salario DOUBLE, \n"
                    + "especialidade VARCHAR); \n");
            executeUpdate(stmt);

            stmt = DAO.getConnection().prepareStatement("CREATE TABLE IF NOT EXISTS consulta( \n"
                    + "id INTEGER PRIMARY KEY AUTO_INCREMENT, \n"
                    + "data TIMESTAMP, \n"
                    + "diagnostico VARCHAR, \n"
                    + "id_animal INTEGER, \n"
                    + "id_vet INTEGER, \n"
                    + "preco DOUBLE, \n"
                    + "FOREIGN KEY (id_animal) REFERENCES animal(id), \n"
                    + "FOREIGN KEY (id_vet) REFERENCES veterinario(id)); \n");
            executeUpdate(stmt);

            stmt = DAO.getConnection().prepareStatement("CREATE TABLE IF NOT EXISTS recepcionista( \n"
                    + "id INTEGER PRIMARY KEY AUTO_INCREMENT, \n"
                    + "nome VARCHAR, \n"
                    + "email VARCHAR, \n"
                    + "telefone VARCHAR, \n"
                    + "salario DOUBLE, \n"
                    + "endereco VARCHAR); \n");
            executeUpdate(stmt);

            stmt = DAO.getConnection().prepareStatement("CREATE TABLE IF NOT EXISTS gerente( \n"
                    + "id INTEGER PRIMARY KEY AUTO_INCREMENT, \n"
                    + "salario DOUBLE, \n"
                    + "nome VARCHAR, \n"
                    + "email VARCHAR, \n"
                    + "telefone VARCHAR); \n");
            executeUpdate(stmt);

            stmt = DAO.getConnection().prepareStatement("CREATE TABLE IF NOT EXISTS venda( \n"
                    + "id INTEGER PRIMARY KEY AUTO_INCREMENT, \n"
                    + "dataHora TIMESTAMP, \n"
                    + "valorTotal DOUBLE); \n");
            executeUpdate(stmt);

            stmt = DAO.getConnection().prepareStatement("CREATE TABLE IF NOT EXISTS produto( \n"
                    + "id INTEGER PRIMARY KEY AUTO_INCREMENT, \n"
                    + "nome VARCHAR, \n"
                    + "descricao VARCHAR, \n"
                    + "preco DOUBLE, \n"
                    + "quantidadeEmEstoque INTEGER); \n");
            executeUpdate(stmt);

            stmt = DAO.getConnection().prepareStatement("CREATE TABLE IF NOT EXISTS venda_produto( \n"
                    + "id INTEGER PRIMARY KEY AUTO_INCREMENT, \n"
                    + "quantidade INTEGER, \n"
                    + "produto_id INTEGER, \n"
                    + "venda_id INTEGER, \n"
                    + "FOREIGN KEY (venda_id) REFERENCES venda(id), \n"
                    + "FOREIGN KEY (produto_id) REFERENCES produto(id)); \n");
            executeUpdate(stmt);

            stmt = DAO.getConnection().prepareStatement("CREATE TABLE IF NOT EXISTS estoque( \n"
                    + "id INTEGER PRIMARY KEY AUTO_INCREMENT, \n"
                    + "produto_id INTEGER, \n"
                    + "FOREIGN KEY(produto_id) REFERENCES produto(id)); \n");
            executeUpdate(stmt);

            stmt = DAO.getConnection().prepareStatement("CREATE TABLE IF NOT EXISTS agenda( \n"
                    + "id INTEGER PRIMARY KEY AUTO_INCREMENT, \n"
                    + "consulta_id INTEGER, \n"
                    + "FOREIGN KEY(consulta_id) REFERENCES consulta(id)); \n");
            executeUpdate(stmt);

            stmt = DAO.getConnection().prepareStatement("CREATE TABLE IF NOT EXISTS relatorio( \n"
                    + "id INTEGER PRIMARY KEY AUTO_INCREMENT, \n"
                    + "periodo VARCHAR, \n"
                    + "venda_id INTEGER, \n"
                    + "consulta_id INTEGER, \n"
                    + "FOREIGN KEY(venda_id) REFERENCES venda(id), \n"
                    + "FOREIGN KEY(consulta_id) REFERENCES consulta(id)); \n");
            executeUpdate(stmt);
            
            stmt = DAO.getConnection().prepareStatement("CREATE TABLE IF NOT EXISTS usuario(\n"
                    + "tipo VARCHAR,\n"
                    + "senha VARCHAR,\n"
                    + "dn_id INTEGER,\n"
                    + "id_dono INTEGER)");
            executeUpdate(stmt);

            return true;
        } catch (SQLException ex) {
            Logger.getLogger(DAO.class.getName()).log(Level.SEVERE, null, ex);
        }
        return false;
    }
}
