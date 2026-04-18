package br.com.projectPoo;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class departamentoDAO {
    private Connection connection;

    public  departamentoDAO(){
        ConnectionFactory cf = new ConnectionFactory();
        connection = cf.getConnection();
    }

    public void insetDep(departamento departamento){
        String sql = "insert into departamento (id, nome) values (?, ?)";
        try(PreparedStatement stmt = connection.prepareStatement(sql)){
            stmt.setInt(1,departamento.getId());
            stmt.setString(2,departamento.getNome());
            stmt.execute();
        }catch (SQLException e ){
            System.out.println("Erro ao inserir departamento!");
            e.printStackTrace();
        }
    }
    public departamento listarDepId (int id){
        departamento d = null;
        String sql = "select * from departamento where id = ?";
        try(PreparedStatement stmt = connection.prepareStatement(sql)){
            stmt.setInt(1,id);
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                d = new departamento(id,rs.getString("nome"));
            }
        }catch (SQLException e ){
            System.out.println("Erro ao inserir departamento!");
            e.printStackTrace();
        }
        return d;
    }

}
