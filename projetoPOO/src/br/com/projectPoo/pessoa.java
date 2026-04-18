package br.com.projectPoo;

import java.sql.Date;
import java.time.LocalDate;

public abstract class pessoa {
    private String nome;
    private String cpf;
    private LocalDate dataNascimento;

    public pessoa(String nome, String cpf, LocalDate dataNascimento) {
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getCpf() {
        return cpf;
    }

    public void setCpf(String cpf) {
        this.cpf = cpf;
    }

    public LocalDate getDataNascimento() {
        return dataNascimento;
    }

    public void setDataNascimento(Date dataNascimento) {
        this.dataNascimento = dataNascimento.toLocalDate();
    }
}
