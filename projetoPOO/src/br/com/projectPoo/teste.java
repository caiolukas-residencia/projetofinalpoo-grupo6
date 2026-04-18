package br.com.projectPoo;

import java.sql.Connection;
import java.time.LocalDate;

public class teste {
    static void main(String[] args) {
        departamentoDAO dep = new departamentoDAO();
        funcionarioDAO func = new funcionarioDAO();

       // dep.insetDep(new departamento(1,"financeiro"));
        func.insertFunc(new funcionario("jovem dex","12345678909", LocalDate.parse("2000-03-01"),2800,1));

    }
}
