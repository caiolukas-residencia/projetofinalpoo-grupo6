package br.com.projectPoo;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.time.LocalDate;

public class folhaPagamentoDAO {
    private Connection connection;
    private calcular calcular = new calcularImpostos();
     public folhaPagamentoDAO(){
         ConnectionFactory cf=new ConnectionFactory();
         connection = cf.getConnection();
     }

     public void insertPagamento(funcionario func){
         String sql = "insert into folha_pagamento (cpf_funcionario,data,inss,ir,liquido) values (?, ?, ?, ?, ?)";

         double inss = calcular.calcularInss(func.getSalarioBruto());
         int quantDepdt = (func.getDependente() != null) ? func.getDependente().size():0;
         double ir = calcular.calcularIr(func.getSalarioBruto(), inss,quantDepdt);
         double salarioLiquido = func.getSalarioBruto() - inss - ir;

         try( PreparedStatement stmt = connection.prepareStatement(sql)){
             stmt.setString(1,func.getCpf());
             stmt.setDate(2,java.sql.Date.valueOf(LocalDate.now()));
             stmt.setDouble(3,inss);
             stmt.setDouble(4,ir);
             stmt.setDouble(5,salarioLiquido);
             stmt.execute();
         }catch (SQLException e){
             System.out.println("Erro ao inserir pagamento!");
             e.printStackTrace();
         }
     }

}
