package br.pucrs.caiomadeira;

public class Conta {
    private double saldo;
    
    public Conta() {
        this.saldo = 0.0;
    }

    public Conta(double saldo) {
        this.saldo = saldo;
    }

    public double getSaldo() {
        return this.saldo;
    }
    
    public void setSaldo(double saldo) {
        this.saldo = saldo;
    }
    public void depositar(double valor) {
        saldo = saldo + valor;
    }
    public void sacar(double valor) {
        saldo = saldo - valor;
    }

    public void transferir(Conta contaDestino, double valor) {
        contaDestino.depositar(valor);
        setSaldo(this.saldo - valor);
    }
    
}