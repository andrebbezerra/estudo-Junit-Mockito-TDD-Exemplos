package org.example;

public class ContaBancaria {
    private double saldo;

    public ContaBancaria(double saldo) {
        this.saldo = saldo;
    }

    public double getSaldo() {
        return saldo;
    }

    public void depositar(double valor) {
        if(valor <= 0){
            throw new IllegalArgumentException("O valor do depósito deve ser maior que zero");
        }
        this.saldo += saldo;
    }

    public void sacar(double valor) {
        if(valor > this.saldo){
            throw new IllegalStateException("Saldo insuficiente para o saque");
        }
        this.saldo -= valor;
    }
}
