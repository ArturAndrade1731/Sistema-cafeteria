package com.estudano.cafeteria.pessoas;

public class Funcionario extends Pessoa {

    private String cargo;
    private double salario;

    public Funcionario(String nome, String cargo, double salario) {
        super(nome, 0); // Chama o construtor da classe Pessoa
        this.cargo = cargo;
        this.salario = salario;
    }

    public double getSalario() {
        return salario;
    }

    public String getCargo() {
        return cargo;
    }

    public void setSalario(double salario) {
        this.salario = salario;
    }

}
