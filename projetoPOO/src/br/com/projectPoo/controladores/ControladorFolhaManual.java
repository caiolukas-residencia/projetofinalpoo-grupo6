package controller;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

import exception.CPFInvalidoException;
import exception.ParentescoInvalidoException;
import exception.SalarioInvalidoException;
import model.CalculadorINSS;
import model.CalculadorIRRF;
import model.Departamento;
import model.Dependente;
import model.FolhaPagamento;
import model.Funcionario;
import model.Parentesco;
import persistense.DepartamentoDao;
import persistense.FolhaPagamentoDao;
import persistense.FuncionarioDao;

public class ControladorFolhaManual {
	private CalculadorINSS servicoINSS;
	private CalculadorIRRF servicoIRRF;
	private FuncionarioDAO funcDAO;
	private FolhaPagamentoDAO folhaDAO;

	public ControladorFolhaManual(CalculadorINSS servicoINSS, CalculadorIRRF servicoIRRF, FuncionarioDAO funcDAO,
			FolhaPagamentoDAO folhaDAO) {
		super();
		this.servicoINSS = servicoINSS;
		this.servicoIRRF = servicoIRRF;
		this.funcDAO = funcDAO;
		this.folhaDAO = folhaDAO;
	}

	public void iniciarCadastro() {
		try (Scanner sc = new Scanner(System.in)) {
			System.out.println("===================== Cadastrar Funcionário =====================");
			System.out.println("Nome:");
			String nome = sc.nextLine();
			System.out.println("Cpf:");
			String cpf = sc.nextLine();
			System.out.println("Data de Nascimento:");
			LocalDate dataNascimento = LocalDate.parse(sc.nextLine());
			System.out.println("Salário Bruto: ");
			double salarioBruto = Double.parseDouble(sc.nextLine());
			System.out.println("Id do Departamento:");
			int id = Integer.parseInt(sc.nextLine());

			DepartamentoDAO departamentoDAO = new DepartamentoDao();
			Departamento departamento = departamentoDAO.buscarPorId(id);

			Funcionario f = new Funcionario(nome, cpf, dataNascimento, salarioBruto, departamento);

			List<Dependente> dependentes = new ArrayList<>();

			System.out.println("Quantidade de dependentes do funcionário: ");
			int qtdDependentes = Integer.parseInt(sc.nextLine());

			for (int i = 0; i < qtdDependentes; i++) {

				System.out.println("\nDependente " + (i + 1));

				System.out.print("Nome do dependente: ");
				String nomeDep = sc.nextLine();

				System.out.print("CPF do dependente: ");
				String cpfDep = sc.nextLine();

				System.out.print("Data de nascimento: ");
				LocalDate dataDep = LocalDate.parse(sc.nextLine());

				System.out.println("Parentesco (PAI, MAE, FILHO, FILHA, AVO, CONJUGE, OUTROS): ");
				String parentescoStr = sc.nextLine();
				Parentesco parentesco = Parentesco.ParaStrng(parentescoStr);

				Dependente d = new Dependente(nomeDep, cpfDep, dataDep, parentesco);

				dependentes.add(d);
				f.adicionarDependente(d);

			}

			// Salvando o funcionário
			funcDao.salvar(f);
			
			System.out.println("Funcionário cadastrado!");

			// Calculando
			double descontoINSS = servicoINSS.calcular(f);
			double descontoIR = servicoIRRF.calcular(f);

			double salarioLiquido = salarioBruto - descontoINSS - descontoIR;

			// Salvando folha
			FolhaPagamento folha = new FolhaPagamento(f, descontoINSS, descontoIR);

			folhaDAO.salvar(folha);

			// Saída de dados
			String saida = f.getNome() + ";" + f.getCpf() + ";" + String.format("%.2f", descontoINSS) + ";"
					+ String.format("%.2f", descontoIR) + ";" + String.format("%.2f", salarioLiquido);

			System.out.println(saida);
		} catch (ParentescoInvalidoException e) {
		    System.err.println(e.getMessage());

		} catch (SalarioInvalidoException e) {
		    System.err.println("Salário Bruto inválido: " + e.getMessage());

		} catch (CPFInvalidoException e) {
		    System.err.println("CPF do funcionário inválido: " + e.getMessage());

		} catch (Exception e) {
		    System.err.println("Erro não esperado: ");
		    e.getStackTrace();
		}

	}
}
