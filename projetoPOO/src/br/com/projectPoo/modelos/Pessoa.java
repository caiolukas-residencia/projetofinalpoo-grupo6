package br.com.projectPoo.modelos;

import br.com.projectPoo.excecoes.CPFInvalidoException;

import java.time.LocalDate;

public abstract class Pessoa {
    private String nome;
    private String cpf;
    private LocalDate dataNascimento;

    public Pessoa(String nome, String cpf, LocalDate dataNascimento) throws CPFInvalidoException {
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
        if (cpf == null) {
            throw new CPFInvalidoException("O CPF não pode ser vazio.");
        }
        String cpfLimpo = cpf.replace(".", "").replace("-", "");

        if (!cpfLimpo.matches("\\d{11}")) {
            throw new CPFInvalidoException("O CPF deve conter exatamente 11 dígitos numéricos.");
        }

        this.cpf = cpfLimpo;
    }

    public LocalDate getDataNascimento() {
        return dataNascimento;
    }

    public void setDataNascimento(LocalDate dataNascimento) {
        this.dataNascimento = dataNascimento;
    }
}
