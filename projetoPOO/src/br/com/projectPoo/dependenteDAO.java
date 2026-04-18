package br.com.projectPoo;

import java.sql.*;
import java.time.LocalDate;
import java.util.List;

import static br.com.projectPoo.parentesco.FILHO;


public class dependenteDAO {
    private Connection connection;

    public dependenteDAO(){
        ConnectionFactory cf = new ConnectionFactory();
        connection = cf.getConnection();
    }

    public void insertDependente (dependente dependente,String cpfFuncionario){
        String sql = "insert into dependente (nome,cpf,data_nascimento,parentesco,cpf_funcionario) values (?, ?, ?, ?, ?)";
        try(PreparedStatement stmt = connection.prepareStatement(sql)){
            stmt.setString(1,dependente.getNome());
            stmt.setString(2,dependente.getCpf());
            stmt.setDate(3, Date.valueOf(dependente.getDataNascimento()));
            stmt.setString(4,dependente.getParent().name());
            stmt.setString(5,cpfFuncionario);
            stmt.execute();
        }catch (SQLException e ){
            System.out.println("Erro ao inserir dependente!");
            e.printStackTrace();
        }
    }

    public List<dependente> listarDependentesCpf(){
        List<dependente> lista = null;
        String sql = "select * " +
                "from dependente d " +
                "left join funcionario f on f.cpf = d.cpf_funcionario" +
                "where f.cpf ? = ";
        try(PreparedStatement stmt = connection.prepareStatement(sql)){
            ResultSet rs = stmt.executeQuery();
            while(rs.next()){
                Date dataBanco = rs.getDate("data_nascimento");
                LocalDate dataNascimento = dataBanco.toLocalDate();
              //  lista.add(new dependente(rs.getString("nome"),rs.getString("cpf"), dataNascimento, rs.getString("parentesco"),);
            }
        }catch (SQLException e ) {
            System.out.println("Erro ao inserir dependente!");
            e.printStackTrace();
        }
        return lista;
    }


}
