package br.com.projectPoo.repositorios;

import br.com.projectPoo.modelos.Departamento;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class DepartamentoDAO {
    private Connection connection;

    public DepartamentoDAO(Connection connection){
        this.connection = connection;
    }

    public Departamento buscarPorId(int id) {
        String sql = "SELECT * FROM departamento WHERE id = ?";
        Departamento departamento = null;

        try (PreparedStatement stmt = connection.prepareStatement(sql)) {

            stmt.setInt(1, id);

            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    String nome = rs.getString("nome");
                    departamento = new Departamento(id, nome);
                }
            }
        } catch (SQLException e) {
            System.out.println("Erro ao buscar departamento: " + e.getMessage());
        }

        return departamento;
    }

    public List<Departamento> listarTodos() {
        List<Departamento> departamentos = new ArrayList<>();
        String sql = "SELECT * FROM departamento";

        try (PreparedStatement stmt = connection.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                int id = rs.getInt("id");
                String nome = rs.getString("nome");
                departamentos.add(new Departamento(id, nome));
            }

        } catch (SQLException e) {
            System.out.println("Erro ao listar todos os departamentos: " + e.getMessage());
        }

        return departamentos;
    }

}
