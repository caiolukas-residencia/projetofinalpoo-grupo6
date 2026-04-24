package br.com.projectPoo.modelos;

import br.com.projectPoo.excecoes.CPFInvalidoException;
import br.com.projectPoo.excecoes.SalarioInvalidoException;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class Funcionario extends Pessoa {
    public static final double SALARIO_MINIMO = 1412.00;

    private double salarioBruto;
    private List<Dependente> dependentes;
    Departamento departamento;

    public Funcionario(String nome, String cpf, LocalDate dataNascimento, double salarioBruto, Departamento departamento) throws SalarioInvalidoException, CPFInvalidoException {
        super(nome, cpf, dataNascimento);
        this.salarioBruto = salarioBruto;
        this.dependentes = new ArrayList<>();
        this.departamento = departamento;
    }

    public Departamento getDepartamento(){
        return this.departamento;
    }

    public void setDepartamento(Departamento departamento) {
        this.departamento = departamento;
    }

    public double getSalarioBruto() {
        return this.salarioBruto;
    }

    public void setSalarioBruto(double salarioBruto) throws SalarioInvalidoException {
        if(salarioBruto < SALARIO_MINIMO) {
            throw new SalarioInvalidoException("O salário bruto (R$ " + salarioBruto + ") não pode ser menor que o salário mínimo (" + SALARIO_MINIMO + ").");
        }
    }

    public List<Dependente> getDependentes() {
        return dependentes;
    }

    public void adicionarDependente(Dependente d){
        this.dependentes.add(d);
    }

    @Override
    public String toString() {
        return "Funcionario{" +
                "salarioBruto=" + salarioBruto +
                ", dependentes=" + dependentes +
                ", departamento=" + departamento +
                '}';
    }
}
