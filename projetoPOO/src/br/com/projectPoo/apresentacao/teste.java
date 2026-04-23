package br.com.projectPoo.apresentacao;

public class teste {
    public static void main(String[] args) {
        DepartamentoDAO dep = new DepartamentoDAO();
        FuncionarioDAO func = new FuncionarioDAO();
        DependenteDAO depen = new DependenteDAO();

        dep.salvar(new Departamento(1,"financeiro"));
        Funcionario funcionario = new Funcionario("jovendex","12345678909", LocalDate.of(2000,5,12),2800,dep.buscarPorId(1));
        func.salvar(funcionario);

        Dependente dependente = new Dependente("jorge","09876543212",LocalDate.of(2010,5,18), Parentesco.FILHO,funcionario);
        funcionario.adicionarDependente(dependente);

        depen.salvar(dependente);

        FolhaPagamentoDAO pagamento = new FolhaPagamentoDAO();
        pagamento.salvar(funcionario);

        Funcionario funcionario1 = new Funcionario("bernad","03359203421",LocalDate.of(1999,3,18),2800,dep.buscarPorId(1));
        func.salvar(funcionario1);
        pagamento.salvar(funcionario1);
    }
}
