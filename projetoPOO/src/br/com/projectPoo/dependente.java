package br.com.projectPoo;

import java.time.LocalDate;
import java.util.Date;

public class dependente extends pessoa {
    private parentesco parent;

    public dependente(String nome, String cpf, LocalDate dataNascimento, parentesco parent) {
        super(nome, cpf, dataNascimento);
        this.parent = parent;
    }

    public parentesco getParent() {
        return parent;
    }

    public void setParent(parentesco parent) {
        this.parent = parent;
    }
}
