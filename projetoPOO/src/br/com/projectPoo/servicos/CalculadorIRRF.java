package br.com.projectPoo.servicos;

import br.com.projectPoo.modelos.Funcionario;

public class CalculadorIRRF implements CalculadorImposto {

    public static final double DEDUCAO_DEPENDENTE = 189.59;
    @Override
    public double calcular(Funcionario f) {
        CalculadorINSS cINSS = new CalculadorINSS();
        double INSS = cINSS.calcular(f);
        double salarioBruto = f.getSalarioBruto();
        int quantidadeDeDependentes = f.getDependentes().size();

        double baseDeCalculo = salarioBruto - INSS - (quantidadeDeDependentes * DEDUCAO_DEPENDENTE);
        double aliquota;
        double deducao;

        if (baseDeCalculo <= 2259.20) {
            aliquota = 0;
            deducao = 0;
        } else if (baseDeCalculo <= 2826.65) {
            aliquota = 7.5;
            deducao = 169.44;
        } else if (baseDeCalculo <= 3751.05){
            aliquota = 15;
            deducao = 381.44;
        } else if (baseDeCalculo <= 4664.68){
            aliquota = 22.5;
            deducao = 662.77;
        } else {
            aliquota = 27.5;
            deducao = 896;
        }

        return (baseDeCalculo * (aliquota/100)) - deducao;
    }
}
