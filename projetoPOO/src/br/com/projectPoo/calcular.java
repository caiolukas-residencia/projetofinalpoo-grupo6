package br.com.projectPoo;

public interface calcular {
   double calcularInss (double salariobruto);
   double calcularIr (double salarioBruto,double valorInss,int quantidaDependentes);
}
