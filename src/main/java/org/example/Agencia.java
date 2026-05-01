package org.example;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Agencia {
    private int numero;
    private String nome;
    private String endereco;
    private List<Conta> contas;
    private int proximoNumeroConta;

    public Agencia(int numero, String nome, String endereco) {
        if (numero <= 0) {
            throw new BancoException("Número da agência deve ser positivo.");
        }

        this.numero = numero;
        setNome(nome);
        setEndereco(endereco);
        this.contas = new ArrayList<>();
        this.proximoNumeroConta = 1;
    }

    public int getNumero() {
        return numero;
    }

    public void setNumero(int numero) {
        if (numero <= 0) {
            throw new BancoException("Número da agência deve ser positivo.");
        }

        this.numero = numero;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        if (nome == null || nome.isBlank()) {
            throw new BancoException("Nome da agência não pode ser vazio.");
        }

        this.nome = nome;
    }

    public String getEndereco() {
        return endereco;
    }

    public void setEndereco(String endereco) {
        if (endereco == null || endereco.isBlank()) {
            throw new BancoException("Endereço da agência não pode ser vazio.");
        }

        this.endereco = endereco;
    }

    public List<Conta> getContas() {
        return Collections.unmodifiableList(contas);
    }

    public Conta adicionarConta(Titular titular) {
        return adicionarConta(titular, 0);
    }

    public Conta adicionarConta(Titular titular, double saldoInicial) {
        Conta conta = new Conta(this, proximoNumeroConta, titular, saldoInicial);
        adicionarConta(conta);
        proximoNumeroConta++;

        return conta;
    }

    public void adicionarConta(Conta conta) {
        if (conta == null) {
            throw new BancoException("Conta não pode ser nula.");
        }

        if (buscarConta(conta.getNumero()) != null) {
            throw new BancoException("Já existe uma conta com esse número nesta agência.");
        }

        contas.add(conta);

        if (conta.getNumero() >= proximoNumeroConta) {
            proximoNumeroConta = conta.getNumero() + 1;
        }
    }

    public void removerConta(int numero) {
        Conta conta = buscarConta(numero);

        if (conta == null) {
            throw new BancoException("Conta inexistente.");
        }

        contas.remove(conta);
    }

    public Conta buscarConta(int numero) {
        for (Conta conta : contas) {
            if (conta.getNumero() == numero) {
                return conta;
            }
        }

        return null;
    }

    public int getQuantidadeDeContas() {
        return contas.size();
    }

    public void listarContas() {
        System.out.println("\n===== Lista de Contas =====");
        System.out.println("Agência: " + numero + " - " + nome);
        System.out.println("---------------------------");

        if (contas.isEmpty()) {
            System.out.println("Nenhuma conta cadastrada.");
        } else {
            for (Conta conta : contas) {
                System.out.println("Conta nº " + conta.getNumero() + " | Titular: " + conta.getTitular().getNome());
            }
        }

        System.out.println("---------------------------");
        System.out.println("Total de contas: " + contas.size());
        System.out.println("===========================");
    }

    public void exibirContas() {
        listarContas();
    }

    @Override
    public String toString() {
        return "\n--------- Agência ---------" +
                "\nNúmero: " + numero +
                "\nNome: " + nome +
                "\nEndereço: " + endereco +
                "\nQuantidade de contas: " + contas.size() +
                "\n---------------------------";
    }
}