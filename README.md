# projetofinalpoo-grupo6
Repositório para o grupo 6 da matéria de POO do Serratec

O grupo responsável pelo trabalho é composto pelos seguintes alunos:
- Lucas Alves
- Ivy Thedim
- Jhonata Raibolt
- Caio Lukas Monteiro

Para realizar o trabalho, usamos um usuário próprio para o banco de dados, definido no ConnectionFactory:

- private static final String URL = "jdbc:postgresql://localhost:5432/folhaPagamento";
- private static final String USUARIO = "POO";
- private static final String SENHA = "123789";

Porém, tendo a necessidade de modificar o acesso, basta mexer no ConnectionFactory.

Para alicerçar o banco de dados, bem como populá-lo e testá-lo, utilizamos o seguinte script SQL:

create database folhaPagamento;

create table departamento(
id serial primary key,
nome varchar(100) not null);

create table funcionario (
id serial primary key,
nome varchar (100) not null,
cpf varchar(11) not null unique check (cpf ~ '^[0-9]{11}$'),
data_nascimento date not null check (data_nascimento < current_date),
salario_bruto decimal,
id_departamento int not null,
foreign key (id_departamento) references departamento (id));

create table dependente (
id serial primary key,
nome varchar(100) not null,
cpf varchar(11) not null unique check (cpf ~ '^[0-9]{11}$'),
data_nascimento date not null check (data_nascimento < current_date),
parentesco varchar(20),
cpf_funcionario varchar not null,
foreign key (cpf_funcionario) references funcionario (cpf));

create table folha_pagamento(
id serial primary key,
cpf_funcionario varchar not null,
data date default current_date,
inss decimal not null,
ir decimal not null,
liquido decimal not null,
foreign key (cpf_funcionario) references funcionario (cpf));

INSERT INTO departamento (nome) VALUES ('Tecnologia da Informação');
INSERT INTO departamento (nome) VALUES ('Recursos Humanos');         
INSERT INTO departamento (nome) VALUES ('Financeiro');

INSERT INTO funcionario (nome, cpf, data_nascimento, salario_bruto, id_departamento)
VALUES ('João da Silva', '11122233344', '1980-05-15', 5500.00, 1);
INSERT INTO funcionario (nome, cpf, data_nascimento, salario_bruto, id_departamento)
VALUES ('Carlos Pereira', '22233344455', '1992-08-20', 3200.00, 2);
INSERT INTO funcionario (nome, cpf, data_nascimento, salario_bruto, id_departamento)
VALUES ('Fernanda Souza', '77788899900', '1988-12-12', 8150.00, 1);

INSERT INTO dependente (nome, cpf, data_nascimento, parentesco, cpf_funcionario)
VALUES ('Maria da Silva', '99988877766', '2010-10-10', 'FILHO', '11122233344');
INSERT INTO dependente (nome, cpf, data_nascimento, parentesco, cpf_funcionario)
VALUES ('Ana da Silva', '55544433322', '1985-03-05', 'OUTROS', '11122233344');
INSERT INTO dependente (nome, cpf, data_nascimento, parentesco, cpf_funcionario)
VALUES ('Pedro Souza', '12312312312', '2015-01-01', 'FILHO', '77788899900');

(Obs: Funcionários e dependentes foram colocados previamente para testes.)
