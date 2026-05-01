package org.example;

public class Conta {
    private Agencia agencia;
    private int numero;
    private Titular titular;
    private double saldo;

    public Conta(Agencia agencia, int numero, Titular titular) {
        this(agencia, numero, titular, 0);
    }

    public Conta(Agencia agencia, int numero, Titular titular, double saldo) {
        setAgencia(agencia);

        if (numero <= 0) {
            throw new BancoException("Número da conta deve ser positivo.");
        }

        setTitular(titular);

        if (saldo < 0) {
            throw new BancoException("Saldo inicial não pode ser negativo.");
        }

        this.numero = numero;
        this.saldo = saldo;
    }

    public Agencia getAgencia() {
        return agencia;
    }

    public void setAgencia(Agencia agencia) {
        if (agencia == null) {
            throw new BancoException("Agência não pode ser nula.");
        }

        this.agencia = agencia;
    }

    public int getNumero() {
        return numero;
    }

    public Titular getTitular() {
        return titular;
    }

    public void setTitular(Titular titular) {
        if (titular == null) {
            throw new BancoException("Titular não pode ser nulo.");
        }

        this.titular = titular;
    }

    public double getSaldo() {
        return saldo;
    }

    public void depositar(double valor) {
        if (valor <= 0) {
            throw new BancoException("Valor de depósito deve ser maior que zero.");
        }

        saldo += valor;
    }

    public void sacar(double valor) {
        if (valor <= 0) {
            throw new BancoException("Valor de saque deve ser maior que zero.");
        }

        if (saldo < valor) {
            throw new BancoException("Saldo insuficiente.");
        }

        saldo -= valor;
    }

    public void transferir(double valor, Conta contaDestino) {
        if (contaDestino == null) {
            throw new BancoException("Conta de destino inexistente.");
        }

        if (contaDestino == this) {
            throw new BancoException("Não é possível transferir para a mesma conta.");
        }

        sacar(valor);
        contaDestino.depositar(valor);
    }

    @Override
    public String toString() {
        return "\n--------- Conta ---------" +
                "\nAgência: " + agencia.getNumero() +
                "\nNúmero: " + numero +
                "\nTitular: " + titular.getNome() +
                "\nSaldo: R$ " + String.format("%.2f", saldo) +
                "\n-------------------------";
    }
}