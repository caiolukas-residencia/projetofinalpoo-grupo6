import java.util.List;

public class ControladorFolhaLote {

    private LeitorFolhaCSV leitor;
    private EscritorFolhaCSV escritor;
    private CalculadorImposto servicoINSS;
    private CalculadorImposto servicoIRRF;
    private FuncionarioDAO funcionarioDAO;
    private FolhaPagamentoDAO folhaDAO;

    public ControladorFolhaLote() {
        this.leitor        = new LeitorFolhaCSV();
        this.escritor      = new EscritorFolhaCSV();
        this.servicoINSS   = new CalculadorINSS();
        this.servicoIRRF   = new CalculadorIRRF();
        this.funcionarioDAO = new FuncionarioDAO(ConnectionFactory.getConnection());
        this.folhaDAO      = new FolhaPagamentoDAO(ConnectionFactory.getConnection());
    }  public void processarLote(String caminhoEntrada, String caminhoSaida) {

        // 1. Ler funcionários do CSV de entrada
        List<Funcionario> funcionarios = leitor.lerArquivo(caminhoEntrada);

        if (funcionarios == null || funcionarios.isEmpty()) {
            System.out.println("Nenhum funcionário encontrado no arquivo: " + caminhoEntrada);
            return;
        }

        // 2. Processar a folha de cada funcionário
        for (Funcionario funcionario : funcionarios) {

            // Calcular descontos
            double descontoINSS = servicoINSS.calcular(funcionario);
            double descontoIRRF = servicoIRRF.calcular(funcionario);

            double salarioBruto  = funcionario.getSalarioBruto();
            double salarioLiquido = salarioBruto - descontoINSS - descontoIRRF;

            // Criar registro da folha
            FolhaDePagamento folha = new FolhaDePagamento();
            folha.setFuncionario(funcionario);
            folha.setData(java.time.LocalDate.now());
            folha.setValorInss(descontoINSS);
            folha.setValorIr(descontoIRRF);
            folha.setSalarioLiquido(salarioLiquido);

            // Persistir a folha no banco
            folhaDAO.salvar(folha);
        }

        // 3. Exportar resultado para o CSV de saída
        List<FolhaDePagamento> folhasGeradas = folhaDAO.listarHistorico();
        escritor.exportar(caminhoSaida, folhasGeradas);

        System.out.println("Lote processado com sucesso! Saída: " + caminhoSaida);
    }
}