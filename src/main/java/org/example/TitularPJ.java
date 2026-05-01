package org.example;

import java.time.LocalDate;

public class TitularPJ extends Titular {
    private String cnpj;
    private String razaoSocial;

    public TitularPJ(String nome, String endereco, String telefone, LocalDate dataNascimento, String cnpj, String razaoSocial) {
        super(nome, endereco, telefone, dataNascimento);
        setCnpj(cnpj);
        setRazaoSocial(razaoSocial);
    }

    public String getCnpj() {
        return cnpj;
    }

    public void setCnpj(String cnpj) {
        if (cnpj == null || cnpj.isBlank()) {
            throw new BancoException("CNPJ não pode ser vazio.");
        }

        this.cnpj = cnpj;
    }

    public String getRazaoSocial() {
        return razaoSocial;
    }

    public void setRazaoSocial(String razaoSocial) {
        if (razaoSocial == null || razaoSocial.isBlank()) {
            throw new BancoException("Razão social não pode ser vazia.");
        }

        this.razaoSocial = razaoSocial;
    }

    @Override
    public String toString() {
        return super.toString() +
                "\nTipo: Pessoa Jurídica" +
                "\nCNPJ: " + cnpj +
                "\nRazão Social: " + razaoSocial;
    }
}