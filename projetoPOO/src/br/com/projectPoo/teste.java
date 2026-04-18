package br.com.projectPoo;

import java.time.LocalDate;

public class teste {
    static void main(String[] args) {
        departamentoDAO dep = new departamentoDAO();
        funcionarioDAO func = new funcionarioDAO();
        dependenteDAO depen = new dependenteDAO();

        dep.insetDep(new departamento(1,"financeiro"));
        funcionario funcionario = new funcionario("jovendex","12345678909",LocalDate.of(2000,5,12),2800,dep.listarDepId(1));
        func.insertFunc(funcionario);
        dependente dependente = new dependente("jorge","09876543212",LocalDate.of(2010,5,18),parentesco.FILHO);
        funcionario.adicionarDependente(dependente);
        depen.insertDependente(dependente,"12345678909");
        folhaPagamentoDAO pagamento = new folhaPagamentoDAO();
        pagamento.insertPagamento(funcionario);

        funcionario funcionario1 = new funcionario("bernad","03359203421",LocalDate.of(1999,3,18),2800,dep.listarDepId(1));
        func.insertFunc(funcionario1);
        pagamento.insertPagamento(funcionario1);

    }
}
