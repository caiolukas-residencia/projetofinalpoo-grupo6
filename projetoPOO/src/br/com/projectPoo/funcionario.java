package br.com.projectPoo;

import java.time.LocalDate;
import java.util.Date;
import java.util.List;

public class funcionario extends pessoa{
    private double salarioBruto;
    private List<dependente> dependente;
    departamento Departamento;

    public funcionario(String nome, String cpf, LocalDate dataNascimento, double salarioBruto, departamento depart, List <dependente> dependente) {
        super(nome, cpf, dataNascimento);
        this.salarioBruto = salarioBruto;
        this.Departamento = depart;
        this.dependente = dependente;
    }

    public void adicionarDependente(dependente d){

    }

    public double getSalarioBruto() {
        return salarioBruto;
    }
}
