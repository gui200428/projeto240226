package org.example.models;

public class ContaBancaria {
    private String titular;
    private double saldo;

    // metodo construtor - ao iniciar a classe precisa passar os parametros
    public ContaBancaria(String titular, double saldo){
        this.saldo = saldo;
        this.titular = titular;
    }

    // metodo construtor sem parametros - usado para iniciar a classe sem parametros
    public ContaBancaria(){}

    // Getters e setters
    public String getTitular() {
        return titular;
    }

    public void setTitular(String titular) {
        this.titular = titular;
    }

    public double getSaldo() {
        return saldo;
    }

    public void setSaldo(double saldo) {
        this.saldo = saldo;
    }
}
