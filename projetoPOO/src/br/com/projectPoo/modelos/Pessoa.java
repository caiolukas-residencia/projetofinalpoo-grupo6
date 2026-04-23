package br.com.projectPoo.modelos;

import java.time.LocalDate;

public abstract class Pessoa {
    private String nome;
    private String cpf;
    private LocalDate dataNascimento;

    public Pessoa(String nome, String cpf, LocalDate dataNascimento) throws CPFInvalidoException { // todo: Lançar CPFInvalidoException
        this.nome=nome;
        this.setCpf(cpf);
        this.dataNascimento=dataNascimento;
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

    public void setCpf(String cpf) throws CPFInvalidoException {
        if (cpf == null || !cpf.matches("\\d{14}")) {
            throw new CPFInvalidoException("O CPF deve conter exatamente 14 dígitos (123.456.789-12)."); // todo: Lançar CPFInvalidoException
        }
        this.cpf = cpf;
    }

    public LocalDate getDataNascimento() {
        return dataNascimento;
    }

    public void setDataNascimento(LocalDate dataNascimento) {
        this.dataNascimento = dataNascimento;
    }
}
