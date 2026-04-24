package br.com.projectPoo.controladores;

import java.sql.Connection;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

import br.com.projectPoo.repositorios.FolhaPagamentoDAO;
import br.com.projectPoo.repositorios.FuncionarioDAO;
import br.com.projectPoo.excecoes.CPFInvalidoException;
import br.com.projectPoo.excecoes.ParentescoInvalidoException;
import br.com.projectPoo.excecoes.SalarioInvalidoException;
import br.com.projectPoo.servicos.CalculadorINSS;
import br.com.projectPoo.servicos.CalculadorIRRF;
import br.com.projectPoo.modelos.Departamento;
import br.com.projectPoo.modelos.Dependente;
import br.com.projectPoo.modelos.FolhaPagamento;
import br.com.projectPoo.modelos.Funcionario;
import br.com.projectPoo.modelos.Parentesco;
import br.com.projectPoo.repositorios.DepartamentoDAO;
import br.com.projectPoo.servicos.ServicoGeradorFolha;
import br.com.projectPoo.utilitarios.ConnectionFactory;

public class ControladorFolhaManual {
	private final FuncionarioDAO funcDAO;
	private final FolhaPagamentoDAO folhaDAO;
	private final DepartamentoDAO depDAO;
	private final ServicoGeradorFolha geradorFolha;

	public ControladorFolhaManual() {
		super();
		this.geradorFolha = new ServicoGeradorFolha();

		Connection connection = ConnectionFactory.getConnection();

		this.funcDAO 	  = new FuncionarioDAO(connection);
		this.folhaDAO 	  = new FolhaPagamentoDAO(connection);
		this.depDAO		  = new DepartamentoDAO(connection);

	}

	public void iniciarCadastro(Scanner sc) {
		boolean continuar = true;

		while (continuar) {
			System.out.println("\n===================== Cadastrar Funcionário =====================");

			try {
				System.out.print("Nome: ");
				String nome = sc.nextLine();

				System.out.print("Cpf: ");
				String cpf = sc.nextLine();

				System.out.print("Data de Nascimento (AAAA-MM-DD): ");
				LocalDate dataNascimento = LocalDate.parse(sc.nextLine());

				System.out.print("Salário Bruto: ");
				double salarioBruto = Double.parseDouble(sc.nextLine());

				System.out.print("Id do Departamento: ");
				int id = Integer.parseInt(sc.nextLine());

				Departamento departamento = depDAO.buscarPorId(id);

				Funcionario f = new Funcionario(nome, cpf, dataNascimento, salarioBruto, departamento);

				List<Dependente> dependentes = new ArrayList<>();

				System.out.print("Quantidade de dependentes do funcionário: ");
				int qtdDependentes = Integer.parseInt(sc.nextLine());

				for (int i = 0; i < qtdDependentes; i++) {
					System.out.println("\nDependente " + (i + 1));

					System.out.print("Nome do dependente: ");
					String nomeDep = sc.nextLine();

					System.out.print("CPF do dependente: ");
					String cpfDep = sc.nextLine();

					System.out.print("Data de nascimento (AAAA-MM-DD): ");
					LocalDate dataDep = LocalDate.parse(sc.nextLine());

					System.out.print("Parentesco (PAI, MAE, FILHO, FILHA, AVO, CONJUGE, OUTROS): ");
					String parentescoStr = sc.nextLine();
					Parentesco parentesco = Parentesco.valueOf(parentescoStr.toUpperCase()); // Ajustado para o padrão Java

					Dependente d = new Dependente(nomeDep, cpfDep, dataDep, parentesco, f);

					dependentes.add(d);
					f.adicionarDependente(d);
				}

				// Salvando o funcionário
				funcDAO.salvar(f);
				System.out.println("Funcionário cadastrado no banco!");

				// Salvando folha (Usando a sua nova Fachada!)
				FolhaPagamento folha = geradorFolha.gerarPara(f);
				folhaDAO.salvar(folha);
				System.out.println("Folha de pagamento gerada e salva!");

				// Saída de dados (Lembre-se de confirmar se os getters da folha estão com estes nomes mesmo)
				String saida = f.getNome() + ";" + f.getCpf() + ";"
						+ String.format("%.2f", folha.getValorInss()) + ";"
						+ String.format("%.2f", folha.getValorIr()) + ";"
						+ String.format("%.2f", folha.getSalarioLiquido());

				System.out.println("\nResumo: " + saida);

			} catch (ParentescoInvalidoException e) {
				System.err.println("Erro de Parentesco: " + e.getMessage());
			} catch (SalarioInvalidoException e) {
				System.err.println("Salário Bruto inválido: " + e.getMessage());
			} catch (CPFInvalidoException e) {
				System.err.println("CPF inválido: " + e.getMessage());
			} catch (Exception e) {
				System.err.println("Erro não esperado: " + e.getMessage());
			}

			System.out.print("\nDeseja cadastrar outro funcionário? (S/N): ");
			String resposta = sc.nextLine();

			if (resposta.equalsIgnoreCase("N")) {
				continuar = false;
				System.out.println("Saindo do modo de cadastro manual...");
			}
		}

	}
}
