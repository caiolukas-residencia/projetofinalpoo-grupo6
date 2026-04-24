package br.com.projectPoo.repositorios;

import br.com.projectPoo.excecoes.CPFInvalidoException;
import br.com.projectPoo.excecoes.ParentescoInvalidoException;
import br.com.projectPoo.modelos.Funcionario;
import br.com.projectPoo.modelos.Dependente;
import br.com.projectPoo.modelos.Parentesco;

import java.sql.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;


public class DependenteDAO {
    private Connection connection;

    public DependenteDAO(Connection connection){
        this.connection = connection;
    }

    public void salvar(Dependente d){
        String sql = "insert into dependente (nome,cpf,data_nascimento,parentesco,cpf_funcionario) values (?, ?, ?, ?, ?)";
        try(PreparedStatement stmt = connection.prepareStatement(sql)){
            stmt.setString(1,d.getNome());
            stmt.setString(2,d.getCpf());
            stmt.setDate(3, Date.valueOf(d.getDataNascimento()));
            stmt.setString(4,d.getParentesco().name());
            stmt.setString(5,d.getParente().getCpf());
            stmt.execute();
        }catch (SQLException e ){
            System.out.println("Erro ao inserir dependente!");
            e.printStackTrace();
        }
    }

    public List<Dependente> listarDependentesPorFuncionario(Funcionario f) {
        List<Dependente> dependentes = new ArrayList<>();
        String sql = "SELECT * FROM dependente WHERE cpf_funcionario = ?";

        try (PreparedStatement stmt = connection.prepareStatement(sql)) {

            stmt.setString(1, f.getCpf());

            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    String cpf = rs.getString("cpf");
                    String nome = rs.getString("nome");
                    LocalDate nascimento = rs.getDate("data_nascimento").toLocalDate();
                    Parentesco parentesco = Parentesco.valueOf(rs.getString("parentesco").toUpperCase());
                    Dependente dependente = new Dependente(nome, cpf, nascimento, parentesco, f);

                    dependentes.add(dependente);
                }
            }

        } catch (SQLException e) {
            System.out.println("Erro de banco de dados ao buscar dependentes: " + e.getMessage());
        } catch (CPFInvalidoException e) {
            System.out.println("Erro de validação de CPF ao remontar dependente: " + e.getMessage());
        } catch (ParentescoInvalidoException e) {
            System.out.println("Erro de consulta de Parentesco ao remontar dependente: " + e.getMessage());
        }

        return dependentes;
    }


}
