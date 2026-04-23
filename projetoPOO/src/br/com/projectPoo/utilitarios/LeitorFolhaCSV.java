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
 *   Linha de funcionário: FUNCIONARIO;cpf;nome;dataNascimento;salarioBruto;idDepartamento
 *   Linha de dependente:  DEPENDENTE;cpf;nome;dataNascimento;parentesco;cpfTitular
 *
 * Exemplo:
 *   FUNCIONARIO;123.456.789-00;Ana Silva;1990-05-20;5000.00;1
 *   DEPENDENTE;000.111.222-33;João Silva;2015-03-10;FILHO;123.456.789-00
 */
public class LeitorFolhaCSV {

    private static final String SEPARADOR      = ";";
    private static final String TIPO_FUNC      = "FUNCIONARIO";
    private static final String TIPO_DEP       = "DEPENDENTE";
    private static final DateTimeFormatter FMT = DateTimeFormatter.ofPattern("yyyy-MM-dd");

    /**
     * Lê o arquivo CSV no caminho informado e retorna a lista de funcionários.
     * Dependentes são automaticamente vinculados ao seu titular pelo CPF.
     */
    public List<Funcionario> lerArquivo(String caminho) {
        List<Funcionario> funcionarios = new ArrayList<>();

        try (BufferedReader br = new BufferedReader(new FileReader(caminho))) {

            String linha;
            int numeroLinha = 0;

            while ((linha = br.readLine()) != null) {
                numeroLinha++;
                linha = linha.trim();

                // Ignorar linhas vazias e comentários
                if (linha.isEmpty() || linha.startsWith("#")) {
                    continue;
                }

                String[] campos = linha.split(SEPARADOR);

                if (campos.length == 0) {
                    continue;
                }

                String tipo = campos[0].trim().toUpperCase();

                switch (tipo) {
                    case TIPO_FUNC:
                        Funcionario f = instanciarFuncionario(campos, numeroLinha);
                        if (f != null) {
                            funcionarios.add(f);
                        }
                        break;

                    case TIPO_DEP:
                        Dependente d = instanciarDependente(campos, numeroLinha);
                        if (d != null) {
                            try {
                                vincularDependente(d, funcionarios, numeroLinha);
                            } catch (DependenteSemTitularException e) {
                                System.err.println(e.getMessage());
                                
                            }
                        }
                        break;

                    default:
                        System.err.printf("[Linha %d] Tipo desconhecido ignorado: '%s'%n",
                                          numeroLinha, campos[0]);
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
        // Esperamos exatamente 6 campos
        if (campos.length < 6) {
            System.err.printf("[Linha %d] Funcionário com campos insuficientes (%d). Ignorado.%n",
                              numeroLinha, campos.length);
            return null;
        }

        try {
            String cpf           = campos[1].trim();
            String nome          = campos[2].trim();
            LocalDate nascimento = LocalDate.parse(campos[3].trim(), FMT);
            double salarioBruto  = Double.parseDouble(campos[4].trim().replace(",", "."));
            int idDepartamento   = Integer.parseInt(campos[5].trim());

            Funcionario funcionario = new Funcionario();
            funcionario.setCpf(cpf);
            funcionario.setNome(nome);
            funcionario.setDataNascimento(nascimento);
            funcionario.setSalarioBruto(salarioBruto);

            // Vincula o departamento (apenas o ID; o DAO resolve o objeto completo se necessário)
            Departamento dep = new Departamento();
            dep.setId(idDepartamento);
            funcionario.setDepartamento(dep);

            return funcionario;

        } catch (DateTimeParseException e) {
            System.err.printf("[Linha %d] Data inválida para funcionário: '%s'. Ignorado.%n",
                              numeroLinha, campos[3]);
        } catch (NumberFormatException e) {
            System.err.printf("[Linha %d] Valor numérico inválido para funcionário. Ignorado.%n",
                              numeroLinha);
        }

        return null;
    }

    /**
     * Instancia um Dependente a partir dos campos da linha CSV.
     * Campos: DEPENDENTE;cpf;nome;dataNascimento;parentesco;cpfTitular
     */
    Dependente instanciarDependente(String[] campos, int numeroLinha) {
        if (campos.length < 6) {
            System.err.printf("[Linha %d] Dependente com campos insuficientes (%d). Ignorado.%n",
                              numeroLinha, campos.length);
            return null;
        }

        try {
            String cpf           = campos[1].trim();
            String nome          = campos[2].trim();
            LocalDate nascimento = LocalDate.parse(campos[3].trim(), FMT);
            Parentesco parentesco = Parentesco.valueOf(campos[4].trim().toUpperCase());
            String cpfTitular    = campos[5].trim();

            Dependente dependente = new Dependente();
            dependente.setCpf(cpf);
            dependente.setNome(nome);
            dependente.setDataNascimento(nascimento);
            dependente.setParentesco(parentesco);

            // Cria referência temporária ao titular para vinculação posterior
            Funcionario titular = new Funcionario();
            titular.setCpf(cpfTitular);
            dependente.setParente(titular);

            return dependente;

        } catch (DateTimeParseException e) {
            System.err.printf("[Linha %d] Data inválida para dependente: '%s'. Ignorado.%n",
                              numeroLinha, campos[3]);
        } catch (IllegalArgumentException e) {
            System.err.printf("[Linha %d] Parentesco inválido: '%s'. Valores aceitos: %s. Ignorado.%n",
                              numeroLinha, campos[4], java.util.Arrays.toString(Parentesco.values()));
        }

        return null;
    }

    /**
     * Vincula o dependente ao funcionário titular correto, buscando pelo CPF.
     * Lança DependenteSemTitularException se o titular não for encontrado.
     */
    private void vincularDependente(Dependente dependente,
                                    List<Funcionario> funcionarios,
                                    int numeroLinha) {
        String cpfTitular = dependente.getParente().getCpf();

        for (Funcionario f : funcionarios) {
            if (f.getCpf().equals(cpfTitular)) {
                f.adicionarDependente(dependente);
                dependente.setParente(f);
                return;
            }
        }

        // Titular não encontrado — lança a exceção mapeada no diagrama
        throw new DependenteSemTitularException(
            String.format("[Linha %d] Titular com CPF '%s' não encontrado para o dependente '%s'.",
                          numeroLinha, cpfTitular, dependente.getNome())
        );
    }
}