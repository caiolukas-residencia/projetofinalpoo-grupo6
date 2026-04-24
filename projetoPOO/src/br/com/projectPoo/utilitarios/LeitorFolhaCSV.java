package br.com.projectPoo.utilitarios;

import br.com.projectPoo.excecoes.ParentescoInvalidoException;
import br.com.projectPoo.modelos.Departamento;
import br.com.projectPoo.modelos.Dependente;
import br.com.projectPoo.modelos.Funcionario;
import br.com.projectPoo.modelos.Parentesco;
import br.com.projectPoo.excecoes.CPFInvalidoException;
import br.com.projectPoo.excecoes.SalarioInvalidoException;

import java.io.*;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.List;

/**
 * Lê um arquivo CSV e instancia objetos Funcionario e Dependente.
 *
 * Formato esperado do CSV:
 *   Linha de funcionário: nome;cpf;dataNascimento;salarioBruto;idDepartamento
 *   Linha de dependente:  nome;cpf;dataNascimento;parentesco;cpfTitular
 *
 * Exemplo:
 *   Ana Silva;123.456.789-00;1990-05-20;5000.00;1
 *   João Silva;000.111.222-33;2015-03-10;FILHO
 */
public class LeitorFolhaCSV {

    private static final String SEPARADOR = ";";
    private static final DateTimeFormatter FMT = DateTimeFormatter.ofPattern("yyyy-MM-dd");

    /**
     * Lê o arquivo CSV no caminho informado e retorna a lista de funcionários.
     */
    public List<Funcionario> lerArquivo(String caminho) {
        List<Funcionario> funcionarios = new ArrayList<>();

        try (BufferedReader br = new BufferedReader(new FileReader(caminho))) {
            String linha;
            int numeroLinha = 0;

            Funcionario funcionarioAtual = null;

            while ((linha = br.readLine()) != null) {
                numeroLinha++;
                linha = linha.trim();

                if (linha.startsWith("#")) {
                    continue;
                }

                if (linha.isEmpty()) {
                    funcionarioAtual = null;
                    continue;
                }

                String[] campos = linha.split(SEPARADOR);

                if (funcionarioAtual == null) {
                    Funcionario f = instanciarFuncionario(campos, numeroLinha);
                    if (f != null) {
                        funcionarios.add(f);
                        funcionarioAtual = f; // Ele passa a ser o titular das próximas linhas!
                    }
                } else {
                    Dependente d = instanciarDependente(campos, numeroLinha, funcionarioAtual);
                    if (d != null) {
                        funcionarioAtual.adicionarDependente(d);
                    }
                }
            }

        } catch (FileNotFoundException e) {
            System.err.println("Arquivo não encontrado: " + caminho);
        } catch (IOException e) {
            System.err.println("Erro ao ler o arquivo: " + e.getMessage());
        }

        return funcionarios;
    }

    /**
     * Instancia um Funcionario a partir dos campos da linha CSV.
     * Campos: FUNCIONARIO;cpf;nome;dataNascimento;salarioBruto;idDepartamento
     */
    private Funcionario instanciarFuncionario(String[] campos, int numeroLinha) {
        if (campos.length < 5) {
            System.err.printf("[Linha %d] Funcionário com campos insuficientes. Ignorado.%n", numeroLinha);
            return null;
        }

        try {
            String nome = campos[0].trim();
            String cpf = campos[1].trim();
            LocalDate nascimento = LocalDate.parse(campos[2].trim(), FMT);
            double salarioBruto = Double.parseDouble(campos[3].trim().replace(",", "."));
            int idDepartamento = Integer.parseInt(campos[4].trim());

            Departamento dep = new Departamento(idDepartamento, "Nome Temporário");

            return new Funcionario(nome, cpf, nascimento, salarioBruto, dep);

        } catch (DateTimeParseException e) {
            System.err.printf("[Linha %d] Data inválida para funcionário: '%s'. Ignorado.%n",
                    numeroLinha, campos[3]);
        } catch (NumberFormatException e) {
            System.err.printf("[Linha %d] Valor numérico inválido para funcionário. Ignorado.%n",
                    numeroLinha);
        } catch (CPFInvalidoException | SalarioInvalidoException e) {
            System.err.printf("[Linha %d] Erro de validação: %s. Ignorado.%n",
                    numeroLinha, e.getMessage());
        }

        return null;
    }

    /**
     * Instancia um Dependente a partir dos campos da linha CSV.
     * Campos: nome;cpf;dataNascimento;parentesco
     */
    private Dependente instanciarDependente(String[] campos, int numeroLinha, Funcionario titular) {
        if (campos.length < 4) {
            System.err.printf("[Linha %d] Dependente com campos insuficientes. Ignorado.%n", numeroLinha);
            return null;
        }

            try {
                String nome = campos[0].trim();
                String cpf = campos[1].trim();
                LocalDate nascimento = LocalDate.parse(campos[2].trim(), FMT);
                Parentesco parentesco = Parentesco.valueOf(campos[3].trim().toUpperCase());

                return new Dependente(nome, cpf, nascimento, parentesco, titular);

            } catch (DateTimeParseException e) {
                System.err.printf("[Linha %d] Data inválida para dependente: '%s'. Ignorado.%n",
                        numeroLinha, campos[2]);
            } catch (IllegalArgumentException e) {
                System.err.printf("[Linha %d] Parentesco inválido: '%s'. Valores aceitos: %s. Ignorado.%n",
                        numeroLinha, campos[3], java.util.Arrays.toString(Parentesco.values()));
            } catch (CPFInvalidoException e) {
                System.err.printf("[Linha %d] Erro de validação de CPF: %s. Ignorado.%n",
                        numeroLinha, e.getMessage());
            } catch (ParentescoInvalidoException e) {
                System.err.printf("[Linha %d] Erro ao atribuir parentesco, opção inválida. Ignorado.%n",
                        numeroLinha);
            }

        return null;
    }
}
