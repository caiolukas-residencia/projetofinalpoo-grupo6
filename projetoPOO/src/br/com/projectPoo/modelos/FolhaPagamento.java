package br.com.projectPoo.modelos;

import java.time.LocalDate;

public class FolhaPagamento {
    private int id;
    private Funcionario funcionario;
    private LocalDate data;
    private double valorInss;
    private double valorIr;
    private double salarioLiquido;

    // Construtor para processar folhas NOVAS
    public FolhaPagamento(Funcionario funcionario, double valorInss, double valorIr) {
        this.funcionario = funcionario;
        this.valorInss = valorInss;
        this.valorIr = valorIr;
        this.data = LocalDate.now();
        this.salarioLiquido = funcionario.getSalarioBruto() - valorInss - valorIr;
    }

    // Construtor para busca no banco de dados
    public FolhaPagamento(int id, Funcionario funcionario, LocalDate data, double valorInss, double valorIr, double liquido) {
        this.id = id;
        this.funcionario = funcionario;
        this.data = data;
        this.valorInss = valorInss;
        this.valorIr = valorIr;
        this.salarioLiquido = liquido;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public Funcionario getFuncionario() {
        return funcionario;
    }

    public void setFuncionario(Funcionario funcionario) {
        this.funcionario = funcionario;
    }

    public LocalDate getData() {
        return data;
    }

    public void setData(LocalDate data) {
        this.data = data;
    }

    public double getValorInss() {
        return valorInss;
    }

    public void setValorInss(double valorInss) {
        this.valorInss = valorInss;
    }

    public double getValorIr() {
        return valorIr;
    }

    public void setValorIr(double valorIr) {
        this.valorIr = valorIr;
    }

    public double getSalarioLiquido() {
        return salarioLiquido;
    }

    public void setSalarioLiquido(double salarioLiquido) {
        this.salarioLiquido = salarioLiquido;
    }

    @Override
    public String toString() {
        return "folhaPagamento{" +
                "id=" + id +
                ", func=" + funcionario +
                ", data=" + data +
                ", valorInss=" + valorInss +
                ", valorIr=" + valorIr +
                ", salarioLiquido=" + salarioLiquido +
                '}';
    }
}
