package br.com.projectPoo.modelos;

import br.com.projectPoo.excecoes.CPFInvalidoException;
import br.com.projectPoo.excecoes.ParentescoInvalidoException;

import java.time.LocalDate;

public class Dependente extends Pessoa {
    private Parentesco parentesco;
    private Funcionario parente;

    public Dependente(String nome, String cpf, LocalDate dataNascimento, Parentesco parentesco, Funcionario parente) throws CPFInvalidoException, ParentescoInvalidoException {
        super(nome, cpf, dataNascimento);
        this.parentesco = parentesco;
        this.parente = parente;
    }

    public Parentesco getParentesco() {
        return parentesco;
    }

    public void setParentesco(Parentesco parentesco) {
        this.parentesco = parentesco;
    }

    public Funcionario getParente() {
        return parente;
    }

    public void setParente(Funcionario parente) {
        this.parente = parente;
    }

    @Override
    public String toString() {
        return "Dependente{" +
                "parentesco=" + parentesco +
                ", parente=" + parente +
                '}';
    }
}
