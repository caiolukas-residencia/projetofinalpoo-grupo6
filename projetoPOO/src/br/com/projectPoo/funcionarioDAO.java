package br.com.projectPoo;

import java.sql.*;
import java.util.Map;
import java.util.Properties;
import java.util.concurrent.Executor;

import static java.sql.DriverManager.getConnection;

public class funcionarioDAO {
    private Connection connection;

    public funcionarioDAO(){
        ConnectionFactory cf = new ConnectionFactory();
        connection = cf.getConnection();
    }

    public void insertFunc(funcionario funcionario){
        String sql = "insert into funcionario(nome,cpf,data_nascimento,salario_bruto,id_departamento) values (?, ?, ?, ?, ?)";
        try(PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setString(1,funcionario.getNome());
            stmt.setString(2,funcionario.getCpf());
            stmt.setDate(3, java.sql.Date.valueOf(funcionario.getDataNascimento()));
            stmt.setDouble(4,funcionario.getSalarioBruto());
            stmt.setInt(5,funcionario.getIdDepartamento());
            stmt.execute();
        }catch (SQLException e){
            System.out.println("Erro ao inserir funcionário!");
            e.printStackTrace();

        }
    }
}
