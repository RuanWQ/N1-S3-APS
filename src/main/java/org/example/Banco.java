package org.example;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Banco {
    private int numero;
    private String cnpj;
    private String nome;
    private LocalDate dataDeFundacao;
    private List<Agencia> agencias;
    private int proximoNumeroAgencia;

    public Banco(int numero, String cnpj, String nome, LocalDate dataDeFundacao) {
        if (numero <= 0) {
            throw new BancoException("Número do banco deve ser positivo.");
        }

        this.numero = numero;
        setCnpj(cnpj);
        setNome(nome);
        setDataDeFundacao(dataDeFundacao);
        this.agencias = new ArrayList<>();
        this.proximoNumeroAgencia = 1;
    }

    public int getNumero() {
        return numero;
    }

    public void setNumero(int numero) {
        if (numero <= 0) {
            throw new BancoException("Número do banco deve ser positivo.");
        }

        this.numero = numero;
    }

    public String getCnpj() {
        return cnpj;
    }

    public void setCnpj(String cnpj) {
        if (cnpj == null || cnpj.isBlank()) {
            throw new BancoException("CNPJ do banco não pode ser vazio.");
        }

        this.cnpj = cnpj;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        if (nome == null || nome.isBlank()) {
            throw new BancoException("Nome do banco não pode ser vazio.");
        }

        this.nome = nome;
    }

    public LocalDate getDataDeFundacao() {
        return dataDeFundacao;
    }

    public void setDataDeFundacao(LocalDate dataDeFundacao) {
        if (dataDeFundacao == null) {
            throw new BancoException("Data de fundação não pode ser nula.");
        }

        this.dataDeFundacao = dataDeFundacao;
    }

    public List<Agencia> getAgencias() {
        return Collections.unmodifiableList(agencias);
    }

    public Agencia adicionarAgencia(String nome, String endereco) {
        Agencia agencia = new Agencia(proximoNumeroAgencia, nome, endereco);
        adicionarAgencia(agencia);
        proximoNumeroAgencia++;

        return agencia;
    }

    public void adicionarAgencia(Agencia agencia) {
        if (agencia == null) {
            throw new BancoException("Agência não pode ser nula.");
        }

        if (buscarAgencia(agencia.getNumero()) != null) {
            throw new BancoException("Já existe uma agência com esse número neste banco.");
        }

        agencias.add(agencia);

        if (agencia.getNumero() >= proximoNumeroAgencia) {
            proximoNumeroAgencia = agencia.getNumero() + 1;
        }
    }

    public Agencia buscarAgencia(int numero) {
        for (Agencia agencia : agencias) {
            if (agencia.getNumero() == numero) {
                return agencia;
            }
        }

        return null;
    }

    public void removerAgencia(int numero) {
        Agencia agencia = buscarAgencia(numero);

        if (agencia == null) {
            throw new BancoException("Agência inexistente.");
        }

        agencias.remove(agencia);
    }

    public void listarAgencias() {
        System.out.println("\n===== Lista de Agências =====");
        System.out.println("Banco: " + nome);
        System.out.println("-----------------------------");

        if (agencias.isEmpty()) {
            System.out.println("Nenhuma agência cadastrada.");
        } else {
            for (Agencia agencia : agencias) {
                System.out.println("Agência nº " + agencia.getNumero() + " | Nome: " + agencia.getNome());
            }
        }

        System.out.println("-----------------------------");
        System.out.println("Total de agências: " + agencias.size());
        System.out.println("=============================");
    }

    @Override
    public String toString() {
        return "\n--------- Banco ---------" +
                "\nNúmero: " + numero +
                "\nNome: " + nome +
                "\nCNPJ: " + cnpj +
                "\nData de Fundação: " + dataDeFundacao +
                "\nQuantidade de agências: " + agencias.size() +
                "\n-------------------------";
    }
}