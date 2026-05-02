package br.com.zenon;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConnectionFactory {

    private ConnectionFactory() {}

    public static Connection getConnection() {
        try {
            return DriverManager.getConnection("jdbc:mysql://localhost:3307/zenon_frauds", "root", "Gengvp01");
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao conectar com o Banco de Dados :: ", e);
        }
//        try (Connection connection = DriverManager.getConnection("jdbc:mysql://localhost:3307/zenon_frauds", "root", "Gengvp01")) {
//            return connection;
//        } catch (Exception e) {
//            throw new RuntimeException("Erro ao conectar com o Banco de Dados :: ", e);
//        }
    }
}
