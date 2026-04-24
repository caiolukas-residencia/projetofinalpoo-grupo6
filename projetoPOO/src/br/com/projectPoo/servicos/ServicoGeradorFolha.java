package br.com.projectPoo.servicos;

import br.com.projectPoo.modelos.FolhaPagamento;
import br.com.projectPoo.modelos.Funcionario;

public class ServicoGeradorFolha {
    private CalculadorINSS servicoINSS;
    private CalculadorIRRF servicoIRRF;

    public ServicoGeradorFolha() {
        this.servicoINSS = new CalculadorINSS();
        this.servicoIRRF = new CalculadorIRRF();
    }

    public FolhaPagamento gerarPara(Funcionario funcionario) {

        // 1. Calcula os descontos
        double descontoINSS = servicoINSS.calcular(funcionario);
        double descontoIRRF = servicoIRRF.calcular(funcionario);

        // 2. Cria a folha

        return new FolhaPagamento(funcionario, descontoINSS, descontoIRRF);
    }
}
