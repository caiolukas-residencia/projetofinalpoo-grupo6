package br.com.projectPoo.servicos;

import br.com.projectPoo.modelos.Funcionario;

public class CalculadorINSS implements CalculadorImposto {

    public static final double VALOR_TETO_MAXIMO = 951.62;

    @Override
    public double calcular(Funcionario f) {
        double aliquota;
        double deducao;
        double salarioBruto = f.getSalarioBruto();

        if (salarioBruto <= 1518) {
            aliquota = 7.5;
            deducao = 0;
        } else if (salarioBruto <= 2793.88) {
            aliquota = 9;
            deducao = 22.77;
        } else if (salarioBruto <= 4190.83) {
            aliquota = 12;
            deducao = 106.60;
        } else if (salarioBruto <= 8157.41) {
            aliquota = 14;
            deducao = 190.42;
        } else {
            return VALOR_TETO_MAXIMO;
        }
        return (salarioBruto * (aliquota/100)) - deducao;
    }
}
