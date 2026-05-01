package org.example;

import java.time.LocalDate;

public class Titular {
    private String nome;
    private String endereco;
    private String telefone;
    private LocalDate dataNascimento;

    public Titular(String nome, String endereco, String telefone, LocalDate dataNascimento) {
        setNome(nome);
        setEndereco(endereco);
        setTelefone(telefone);
        setDataNascimento(dataNascimento);
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        if (nome == null || nome.isBlank()) {
            throw new BancoException("Nome do titular não pode ser vazio.");
        }

        this.nome = nome;
    }

    public String getEndereco() {
        return endereco;
    }

    public void setEndereco(String endereco) {
        if (endereco == null || endereco.isBlank()) {
            throw new BancoException("Endereço do titular não pode ser vazio.");
        }

        this.endereco = endereco;
    }

    public String getTelefone() {
        return telefone;
    }

    public void setTelefone(String telefone) {
        if (telefone == null || telefone.isBlank()) {
            throw new BancoException("Telefone do titular não pode ser vazio.");
        }

        this.telefone = telefone;
    }

    public LocalDate getDataNascimento() {
        return dataNascimento;
    }

    public void setDataNascimento(LocalDate dataNascimento) {
        if (dataNascimento == null) {
            throw new BancoException("Data de nascimento não pode ser nula.");
        }

        this.dataNascimento = dataNascimento;
    }

    @Override
    public String toString() {
        return "\n--------- Titular ---------" +
                "\nNome: " + nome +
                "\nEndereço: " + endereco +
                "\nTelefone: " + telefone +
                "\nData de Nascimento: " + dataNascimento +
                "\n---------------------------";
    }
}