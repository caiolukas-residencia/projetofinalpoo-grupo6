package br.com.projectPoo.apresentacao;

import br.com.projectPoo.controladores.ControladorFolhaLote;
import br.com.projectPoo.controladores.ControladorFolhaManual;
import br.com.projectPoo.modelos.Departamento;
import br.com.projectPoo.modelos.Funcionario;
import br.com.projectPoo.repositorios.DepartamentoDAO;
import br.com.projectPoo.repositorios.FolhaPagamentoDAO;
import br.com.projectPoo.modelos.FolhaPagamento;
import br.com.projectPoo.repositorios.FuncionarioDAO;
import br.com.projectPoo.utilitarios.ConnectionFactory;

import java.sql.Connection;
import java.util.List;
import java.util.Scanner;

public class Menu {

    private final Scanner scanner;
    private final ControladorFolhaLote controladorLote;
    private final ControladorFolhaManual controladorManual;
    private final FolhaPagamentoDAO folhaDAO;
    private final FuncionarioDAO funcionarioDAO;
    private final DepartamentoDAO departamentoDAO;

    public Menu() {
        this.scanner = new Scanner(System.in);
        this.controladorLote = new ControladorFolhaLote();
        this.controladorManual = new ControladorFolhaManual();

        Connection connection = ConnectionFactory.getConnection();

        this.folhaDAO = new FolhaPagamentoDAO(connection);
        this.funcionarioDAO = new FuncionarioDAO(connection);
        this.departamentoDAO = new DepartamentoDAO(connection);
    }

    public void exibirMenu() {
        int opcao = -1;

        while (opcao != 0) {
            System.out.println("\n========================================");
            System.out.println("   SISTEMA DE FOLHA DE PAGAMENTO        ");
            System.out.println("========================================");
            System.out.println("-- PROCESSAMENTO DE DADOS");
            System.out.println("1. Processar Folha em Lote (Arquivo CSV)");
            System.out.println("2. Inserir Folha Manualmente");
            System.out.println("\n -- RELATÓRIOS DO BANCO DE DADOS --");
            System.out.println("3. Listar Todos os Departamentos");
            System.out.println("4. Listar Funcionários por Departamento");
            System.out.println("5. Listar Histórico de Folhas de Pagamento");
            System.out.println("\n0. Sair do Sistema");
            System.out.println("========================================");
            System.out.print("Escolha uma opção: ");

            try {
                opcao = Integer.parseInt(scanner.nextLine());

                switch (opcao) {
                    case 1:
                        System.out.print("\nDigite o caminho do arquivo CSV a ser processado: ");
                        String caminhoEntrada = scanner.nextLine();
                        System.out.print("\nDigite o caminho para salvar o resultado: ");
                        String caminhoSaida = scanner.nextLine();
                        controladorLote.processarLote(caminhoEntrada, caminhoSaida);
                        break;
                    case 2:
                        controladorManual.iniciarCadastro(scanner);
                        break;
                    case 3:
                        System.out.println("\n--- LISTA DE DEPARTAMENTOS ---");
                        List<Departamento> departamentos = departamentoDAO.listarTodos();

                        if (departamentos.isEmpty()) {
                            System.out.println("Nenhum departamento cadastrado no banco.");
                        } else {
                            System.out.println("ID  | Nome do Departamento");
                            System.out.println("--------------------------");
                            for (Departamento dep : departamentos) {
                                System.out.printf("%-3d | %s\n", dep.getId(), dep.getNome());
                            }
                        }
                        break;
                    case 4:
                        System.out.println("\n--- FUNCIONÁRIOS POR DEPARTAMENTO ---");
                        System.out.print("Digite o ID do Departamento: ");
                        int idBusca = Integer.parseInt(scanner.nextLine());

                        List<Funcionario> funcionariosDep = funcionarioDAO.listarPorDepartamento(idBusca);

                        if (funcionariosDep.isEmpty()) {
                            System.out.println("Nenhum funcionário encontrado para o departamento informado.");
                        } else {
                            System.out.println("Nome                 | CPF         | Salário Bruto");
                            System.out.println("--------------------------------------------------");
                            for (Funcionario func : funcionariosDep) {
                                System.out.printf("%-20s | %s | R$ %.2f\n",
                                        func.getNome(),
                                        func.getCpf(),
                                        func.getSalarioBruto());
                            }
                        }
                        break;
                    case 5:
                        System.out.println("\n--- HISTÓRICO DE FOLHAS NO BANCO ---");
                        List<FolhaPagamento> historico = folhaDAO.listarHistorico();

                        if (historico.isEmpty()) {
                            System.out.println("Nenhuma folha de pagamento encontrada no banco de dados.");
                        } else {
                            for (FolhaPagamento folha : historico) {
                                System.out.printf("Funcionário: %-15s | CPF: %s | Líquido: R$ %.2f\n",
                                        folha.getFuncionario().getNome(),
                                        folha.getFuncionario().getCpf(),
                                        folha.getSalarioLiquido());
                            }
                        }
                        break;
                    case 0:
                        System.out.println("\nEncerrando o sistema. Até logo!");
                        break;
                    default:
                        System.out.println("\nOpção inválida!");
                }
            } catch (NumberFormatException e) {
                System.out.println("\nErro: Por favor, digite apenas números.");
            }
        }
        scanner.close();
    }
}