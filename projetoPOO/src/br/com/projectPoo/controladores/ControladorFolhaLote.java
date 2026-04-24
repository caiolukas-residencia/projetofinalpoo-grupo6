package br.com.projectPoo.controladores;

import br.com.projectPoo.modelos.Dependente;
import br.com.projectPoo.modelos.FolhaPagamento;
import br.com.projectPoo.modelos.Funcionario;
import br.com.projectPoo.repositorios.DependenteDAO;
import br.com.projectPoo.repositorios.FolhaPagamentoDAO;
import br.com.projectPoo.repositorios.FuncionarioDAO;
import br.com.projectPoo.servicos.CalculadorINSS;
import br.com.projectPoo.servicos.CalculadorIRRF;
import br.com.projectPoo.servicos.CalculadorImposto;
import br.com.projectPoo.servicos.ServicoGeradorFolha;
import br.com.projectPoo.utilitarios.ConnectionFactory;
import br.com.projectPoo.utilitarios.EscritorFolhaCSV;
import br.com.projectPoo.utilitarios.LeitorFolhaCSV;

import java.sql.Connection;
import java.util.List;

public class ControladorFolhaLote {

    private final LeitorFolhaCSV leitor;
    private final EscritorFolhaCSV escritor;
    private final ServicoGeradorFolha geradorFolha;
    private final FuncionarioDAO funcionarioDAO;
    private final DependenteDAO dependenteDAO;
    private final FolhaPagamentoDAO folhaDAO;

    public ControladorFolhaLote() {
        this.leitor        = new LeitorFolhaCSV();
        this.escritor      = new EscritorFolhaCSV();
        this.geradorFolha  = new ServicoGeradorFolha();

        Connection connection = ConnectionFactory.getConnection();

        this.funcionarioDAO = new FuncionarioDAO(connection);
        this.dependenteDAO  = new DependenteDAO(connection);
        this.folhaDAO       = new FolhaPagamentoDAO(connection);
    }

    public void processarLote(String caminhoEntrada, String caminhoSaida) {

        // 1. Ler funcionários do CSV de entrada
        List<Funcionario> funcionarios = leitor.lerArquivo(caminhoEntrada);

        if (funcionarios == null || funcionarios.isEmpty()) {
            System.out.println("Nenhum funcionário encontrado no arquivo: " + caminhoEntrada);
            return;
        }

        // 2. Processar a folha de cada funcionário
        for (Funcionario funcionario : funcionarios) {

            // Salvar o funcionário antes
            Funcionario funcionarioExistente = funcionarioDAO.buscarPorCpf(funcionario.getCpf());

            // 2. Só tenta salvar se ele NÃO existir (for null)
            if (funcionarioExistente == null) {
                funcionarioDAO.salvar(funcionario);

                for (Dependente d : funcionario.getDependentes()) {
                    dependenteDAO.salvar(d);
                }
            }

            // Instanciar a folha
            FolhaPagamento folha = geradorFolha.gerarPara(funcionario);

            // Persistir a folha no banco
            folhaDAO.salvar(folha);
        }

        // 3. Exportar resultado para o CSV de saída
        List<FolhaPagamento> folhasGeradas = folhaDAO.listarHistorico();
        escritor.exportar(caminhoSaida, folhasGeradas);

        System.out.println("Lote processado com sucesso! Saída: " + caminhoSaida);
    }
}