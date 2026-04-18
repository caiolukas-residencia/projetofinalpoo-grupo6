package br.com.projectPoo;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class funcionario extends pessoa{
    private double salarioBruto;
    private List<dependente> dependente;
    departamento Departamento;

    public funcionario(String nome, String cpf, LocalDate dataNascimento, double salarioBruto, departamento departamento) {
        super(nome, cpf, dataNascimento);
        this.salarioBruto = salarioBruto;
        this.Departamento = departamento;
    }

    public int getIdDepartamento(){
        return Departamento.getId();
    }

    public double getSalarioBruto() {
        return salarioBruto;
    }

    public void adicionarDependente(dependente dependente){
        if (this.dependente == null) {
            this.dependente = new ArrayList<>();
        }
        this.dependente.add(dependente);
    }

    public List<dependente> getDependente() {
        return dependente;
    }
}
