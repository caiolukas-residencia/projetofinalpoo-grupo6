package br.com.projectPoo.repositorios;

import br.com.projectPoo.modelos.Departamento;
import br.com.projectPoo.modelos.Dependente;
import br.com.projectPoo.modelos.Funcionario;

import java.sql.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import static java.sql.DriverManager.getConnection;

public class FuncionarioDAO {
    private Connection connection;

    public FuncionarioDAO(Connection connection){
        this.connection = connection;
    }

    public void salvar(Funcionario f){
        String sql = "insert into funcionario(nome,cpf,data_nascimento,salario_bruto,id_departamento) values (?, ?, ?, ?, ?)";

        try(PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setString(1,f.getNome());
            stmt.setString(2,f.getCpf());
            stmt.setDate(3, Date.valueOf(f.getDataNascimento()));
            stmt.setDouble(4,f.getSalarioBruto());
            stmt.setInt(5,f.getDepartamento().getId());

            stmt.executeUpdate();
        }catch (SQLException e){
            System.out.println("Erro ao inserir funcionário!");
            e.printStackTrace();

        }
    }

    public Funcionario buscarPorCpf(String cpf) {
        String sql = "SELECT * FROM funcionario WHERE CPF = ?";
        Funcionario funcionario = null;

        try (PreparedStatement stmt = connection.prepareStatement(sql)) {

            stmt.setString(1, cpf);

            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    String nome = rs.getString("nome");
                    LocalDate nascimento = rs.getDate("data_nascimento").toLocalDate();
                    double salarioBruto = rs.getDouble("salario_bruto");
                    int idDepartamento = rs.getInt("id_departamento");

                    DepartamentoDAO departamentoDAO = new DepartamentoDAO();
                    Departamento depto = departamentoDAO.buscarPorId(idDepartamento);

                    funcionario = new Funcionario(cpf, nome, nascimento, salarioBruto, depto);

                    DependenteDAO dependenteDAO = new DependenteDAO(connection);
                    List<Dependente> dependentes = dependenteDAO.listarDependentesPorFuncionario(funcionario);
                    for (Dependente dep : dependentes) {
                        funcionario.adicionarDependente(dep);
                    }
                }
            } catch (Exception e) {
                throw new RuntimeException(e);
            }

        } catch (SQLException e) {
            System.out.println("Erro ao buscar funcionário por CPF: " + e.getMessage());
        } catch (Exception e) { //todo: Lançar CPFInvalidoException e SalarioInvalidoException
            System.out.println("Erro de validação ao remontar funcionário do banco: " + e.getMessage());
        }

        return funcionario; // Não encontrou = null
    }

    public List<Funcionario> listarPorDepartamento(int idDepartamento) {
        String sql = "SELECT * FROM funcionario WHERE id_departamento = ?";
        List<Funcionario> lista = new ArrayList<>();

        try (PreparedStatement stmt = connection.prepareStatement(sql)) {

            stmt.setInt(1, idDepartamento);

            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    String cpf = rs.getString("cpf");
                    Funcionario f = buscarPorCpf(cpf);
                    if (f != null) {
                        lista.add(f);
                    }
                }
            }

        } catch (SQLException e) {
            System.out.println("Erro ao listar funcionários do departamento: " + e.getMessage());
        }

        return lista;
    }
}
