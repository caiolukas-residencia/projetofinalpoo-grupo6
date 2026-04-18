package br.com.projectPoo;

import java.time.LocalDate;

public class folhaPagamento {
    private int id;
    private funcionario func;
    private LocalDate data;
    private double valorInss;
    private double valorIr;
    private double salarioLiquido;

    @Override
    public String toString() {
        return "folhaPagamento{" +
                "id=" + id +
                ", func=" + func +
                ", data=" + data +
                ", valorInss=" + valorInss +
                ", valorIr=" + valorIr +
                ", salarioLiquido=" + salarioLiquido +
                '}';
    }
}
