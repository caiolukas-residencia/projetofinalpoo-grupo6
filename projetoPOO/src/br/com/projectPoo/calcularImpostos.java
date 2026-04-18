package br.com.projectPoo;

public class calcularImpostos implements calcular{

    @Override
    public double calcularInss(double salariobruto) {
        if(salariobruto>0 && salariobruto<=1518){
            return salariobruto * 0.075;
        } else if (salariobruto > 1518 && salariobruto <= 2793.88) {
            return (salariobruto * 0.09) - 22.77;
        } else if (salariobruto > 2793.88 && salariobruto <= 4190.83)  {
            return (salariobruto * 0.12) - 106.60;
        } else if (salariobruto > 4190.83 && salariobruto <= 8157.41) {
            return (salariobruto * 0.14) - 190.42;
        }else {
            return salariobruto - 951.62;
        }
    }

    @Override
    public double calcularIr(double salarioBruto,double valorInss,int quantidadeDependentes) {
        double baseCalculo = salarioBruto - valorInss - (quantidadeDependentes * 189.59);
        double aliquota =0;
        double parcelaDeduzir =0;

        if (baseCalculo > 0 && baseCalculo <= 2259.20) {
            return 0;
        } else if (baseCalculo > 2259.20 && baseCalculo <= 2826.65) {
            aliquota = 0.075;
            parcelaDeduzir = 169.44;
        } else if (baseCalculo > 2826.65 && baseCalculo <= 3751.05) {
            aliquota = 0.15;
            parcelaDeduzir = 381.44;
        } else if (baseCalculo > 3751.44 && baseCalculo <= 4664.68) {
            aliquota = 0.225;
            parcelaDeduzir = 662.77;
        }else {
            aliquota = 0.275;
            parcelaDeduzir = 896;
        }

        double valorIr = (baseCalculo * aliquota) - parcelaDeduzir;
        return Math.max(0,valorIr);
    }
}
