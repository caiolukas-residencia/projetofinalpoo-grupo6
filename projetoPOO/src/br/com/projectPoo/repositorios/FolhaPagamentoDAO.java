package br.com.projectPoo.repositorios;

import br.com.projectPoo.modelos.FolhaPagamento;
import br.com.projectPoo.modelos.Funcionario;

import java.sql.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class FolhaPagamentoDAO {
    private Connection connection;

     public FolhaPagamentoDAO(Connection connection){
         this.connection = connection;
     }

    public void salvar(FolhaPagamento folha) {
        String sql = "INSERT INTO folha_pagamento (cpf_funcionario, data, inss, ir, liquido) VALUES (?, ?, ?, ?, ?)";

        try (PreparedStatement stmt = connection.prepareStatement(sql)) {

            stmt.setString(1, folha.getFuncionario().getCpf());
            stmt.setDate(2, Date.valueOf(folha.getData()));
            stmt.setDouble(3, folha.getValorInss());
            stmt.setDouble(4, folha.getValorIr());
            stmt.setDouble(5, folha.getSalarioLiquido());

            stmt.executeUpdate();

        } catch (SQLException e) {
            System.out.println("Erro ao gravar a folha de pagamento no banco de dados: " + e.getMessage());
        }
    }

    public List<FolhaPagamento> listarHistorico() {
        List<FolhaPagamento> historico = new ArrayList<>();
        String sql = "SELECT * FROM folha_pagamento";

        try (PreparedStatement stmt = connection.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            FuncionarioDAO funcionarioDAO = new FuncionarioDAO(connection);

            while (rs.next()) {
                int id = rs.getInt("id");
                String cpfFuncionario = rs.getString("cpf_funcionario");
                LocalDate data = rs.getDate("data").toLocalDate();
                double inss = rs.getDouble("inss");
                double ir = rs.getDouble("ir");
                double liquido = rs.getDouble("liquido");

                Funcionario titular = funcionarioDAO.buscarPorCpf(cpfFuncionario);

                if (titular != null) {
                    FolhaPagamento folha = new FolhaPagamento(id, titular, data, inss, ir, liquido);
                    historico.add(folha);
                }
            }

        } catch (SQLException e) {
            System.out.println("Erro ao listar o histórico de folhas: " + e.getMessage());
        }

        return historico;
    }



}
