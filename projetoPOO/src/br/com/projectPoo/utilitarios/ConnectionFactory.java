package br.com.projectPoo.utilitarios;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConnectionFactory {
    private static final String URL = "jdbc:postgresql://localhost:5432/folhaPagamento";
    private static final String USUARIO = "POO";
    private static final String SENHA = "123789";

    public static Connection getConnection() {
        System.out.println("Conectando ao banco de dados...");
        try {
            return DriverManager.getConnection(URL, USUARIO, SENHA);
        } catch (SQLException e) {
            throw new RuntimeException("ERRO FATAL: Banco de dados fora do ar ou senha incorreta!", e);
        }
    }
}
