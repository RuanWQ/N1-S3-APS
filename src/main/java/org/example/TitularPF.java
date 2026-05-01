package org.example;

import java.time.LocalDate;

public class TitularPF extends Titular {
    private String cpf;

    public TitularPF(String nome, String endereco, String telefone, LocalDate dataNascimento, String cpf) {
        super(nome, endereco, telefone, dataNascimento);
        setCpf(cpf);
    }

    public String getCpf() {
        return cpf;
    }

    public void setCpf(String cpf) {
        if (cpf == null || cpf.isBlank()) {
            throw new BancoException("CPF não pode ser vazio.");
        }

        this.cpf = cpf;
    }

    @Override
    public String toString() {
        return super.toString() +
                "\nTipo: Pessoa Física" +
                "\nCPF: " + cpf;
    }
}