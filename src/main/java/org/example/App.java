package org.example;


import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class App {
    private static final Scanner scanner = new Scanner(System.in);
    private static final List<Banco> bancos = new ArrayList<>();

    public static void main(String[] args) {
        carregarDadosIniciais();
        menuPrincipal();
    }

    private static void carregarDadosIniciais() {
        Banco nubank = new Banco(
                1,
                "CNPJ_NUBANK",
                "Nubank",
                LocalDate.of(2013, 5, 6)
        );

        Banco picpay = new Banco(
                2,
                "CNPJ_PICPAY",
                "PicPay",
                LocalDate.of(2012, 1, 18)
        );

        Agencia nubankSaoPaulo = nubank.adicionarAgencia(
                "São Paulo",
                "ENDERECO_AGENCIA_SAO_PAULO"
        );

        Agencia nubankFortaleza = nubank.adicionarAgencia(
                "Fortaleza",
                "ENDERECO_AGENCIA_FORTALEZA"
        );

        Agencia picpaySaoPaulo = picpay.adicionarAgencia(
                "São Paulo",
                "ENDERECO_AGENCIA_SAO_PAULO"
        );

        Agencia picpayFortaleza = picpay.adicionarAgencia(
                "Fortaleza",
                "ENDERECO_AGENCIA_FORTALEZA"
        );

        Titular cliente1 = new TitularPF(
                "Cliente Nubank São Paulo",
                "ENDERECO_CLIENTE_1",
                "TELEFONE_CLIENTE_1",
                LocalDate.of(2000, 1, 1),
                "CPF_CLIENTE_1"
        );

        Titular cliente2 = new TitularPF(
                "Cliente Nubank Fortaleza",
                "ENDERECO_CLIENTE_2",
                "TELEFONE_CLIENTE_2",
                LocalDate.of(1998, 5, 10),
                "CPF_CLIENTE_2"
        );

        Titular cliente3 = new TitularPF(
                "Cliente PicPay São Paulo",
                "ENDERECO_CLIENTE_3",
                "TELEFONE_CLIENTE_3",
                LocalDate.of(1995, 8, 20),
                "CPF_CLIENTE_3"
        );

        Titular cliente4 = new TitularPF(
                "Cliente PicPay Fortaleza",
                "ENDERECO_CLIENTE_4",
                "TELEFONE_CLIENTE_4",
                LocalDate.of(2002, 3, 15),
                "CPF_CLIENTE_4"
        );

        Titular empresa1 = new TitularPJ(
                "Empresa Nubank Exemplo",
                "ENDERECO_EMPRESA_1",
                "TELEFONE_EMPRESA_1",
                LocalDate.of(2015, 7, 5),
                "CNPJ_EMPRESA_1",
                "Empresa Nubank Exemplo LTDA"
        );

        Titular empresa2 = new TitularPJ(
                "Empresa PicPay Exemplo",
                "ENDERECO_EMPRESA_2",
                "TELEFONE_EMPRESA_2",
                LocalDate.of(2018, 9, 12),
                "CNPJ_EMPRESA_2",
                "Empresa PicPay Exemplo LTDA"
        );

        nubankSaoPaulo.adicionarConta(cliente1, 1000.0);
        nubankSaoPaulo.adicionarConta(empresa1, 5000.0);

        nubankFortaleza.adicionarConta(cliente2, 1500.0);

        picpaySaoPaulo.adicionarConta(cliente3, 2000.0);
        picpaySaoPaulo.adicionarConta(empresa2, 7000.0);

        picpayFortaleza.adicionarConta(cliente4, 1200.0);

        bancos.add(nubank);
        bancos.add(picpay);
    }

    private static void menuPrincipal() {
        while (true) {
            System.out.println("\n========== Menu Principal ==========");
            System.out.println("1 - Listar bancos");
            System.out.println("2 - Selecionar banco");
            System.out.println("0 - Sair");
            System.out.println("====================================");

            int opcao = lerInteiro("Escolha uma opção: ");

            switch (opcao) {
                case 1 -> listarBancos();
                case 2 -> selecionarBanco();
                case 0 -> sair();
                default -> System.out.println("Opção inválida.");
            }
        }
    }

    private static void listarBancos() {
        if (bancos.isEmpty()) {
            System.out.println("Nenhum banco cadastrado.");
            return;
        }

        System.out.println("\n========== Bancos ==========");

        for (int i = 0; i < bancos.size(); i++) {
            Banco banco = bancos.get(i);
            System.out.println((i + 1) + " - " + banco.getNome());
        }

        System.out.println("============================");
    }

    private static void selecionarBanco() {
        listarBancos();

        if (bancos.isEmpty()) {
            return;
        }

        int indice = lerInteiro("Digite o número do banco: ");

        if (indice < 1 || indice > bancos.size()) {
            System.out.println("Banco inexistente.");
            return;
        }

        Banco banco = bancos.get(indice - 1);
        menuBanco(banco);
    }

    private static void menuBanco(Banco banco) {
        while (true) {
            System.out.println("\n========== Menu do Banco ==========");
            System.out.println("Banco selecionado: " + banco.getNome());
            System.out.println("1 - Listar agências");
            System.out.println("2 - Selecionar agência");
            System.out.println("3 - Exibir dados do banco");
            System.out.println("4 - Voltar");
            System.out.println("0 - Sair");
            System.out.println("===================================");

            int opcao = lerInteiro("Escolha uma opção: ");

            switch (opcao) {
                case 1 -> listarAgenciasSimples(banco);
                case 2 -> selecionarAgencia(banco);
                case 3 -> System.out.println(banco);
                case 4 -> {
                    return;
                }
                case 0 -> sair();
                default -> System.out.println("Opção inválida.");
            }
        }
    }

    private static void listarAgenciasSimples(Banco banco) {
        if (banco.getAgencias().isEmpty()) {
            System.out.println("Nenhuma agência cadastrada.");
            return;
        }

        System.out.println("\n========== Agências ==========");

        for (Agencia agencia : banco.getAgencias()) {
            System.out.println(agencia.getNumero() + " - " + agencia.getNome());
        }

        System.out.println("==============================");
    }

    private static void selecionarAgencia(Banco banco) {
        listarAgenciasSimples(banco);

        if (banco.getAgencias().isEmpty()) {
            return;
        }

        int numero = lerInteiro("Digite o número da agência: ");
        Agencia agencia = banco.buscarAgencia(numero);

        if (agencia == null) {
            System.out.println("Agência inexistente.");
            return;
        }

        menuAgencia(agencia);
    }

    private static void menuAgencia(Agencia agencia) {
        while (true) {
            System.out.println("\n========== Menu da Agência ==========");
            System.out.println("Agência selecionada: " + agencia.getNome());
            System.out.println("1 - Listar contas");
            System.out.println("2 - Selecionar conta");
            System.out.println("3 - Voltar");
            System.out.println("0 - Sair");
            System.out.println("=====================================");

            int opcao = lerInteiro("Escolha uma opção: ");

            switch (opcao) {
                case 1 -> agencia.listarContas();
                case 2 -> selecionarConta(agencia);
                case 3 -> {
                    return;
                }
                case 0 -> sair();
                default -> System.out.println("Opção inválida.");
            }
        }
    }

    private static void selecionarConta(Agencia agencia) {
        agencia.listarContas();

        if (agencia.getContas().isEmpty()) {
            System.out.println("Essa agência não possui contas cadastradas.");
            return;
        }

        int numero = lerInteiro("Digite o número da conta: ");
        Conta conta = agencia.buscarConta(numero);

        if (conta == null) {
            System.out.println("Conta inexistente.");
            return;
        }

        menuConta(agencia, conta);
    }

    private static void menuConta(Agencia agencia, Conta conta) {
        while (true) {
            System.out.println("\n========== Menu da Conta ==========");
            System.out.println("Conta selecionada: " + conta.getNumero());
            System.out.println("Titular: " + conta.getTitular().getNome());
            System.out.printf("Saldo atual: R$ %.2f%n", conta.getSaldo());
            System.out.println("-----------------------------------");
            System.out.println("1 - Sacar");
            System.out.println("2 - Depositar");
            System.out.println("3 - Transferir");
            System.out.println("4 - Exibir dados da conta");
            System.out.println("5 - Voltar");
            System.out.println("0 - Sair");
            System.out.println("===================================");

            int opcao = lerInteiro("Escolha uma opção: ");

            try {
                switch (opcao) {
                    case 1 -> sacar(conta);
                    case 2 -> depositar(conta);
                    case 3 -> transferir(agencia, conta);
                    case 4 -> System.out.println(conta);
                    case 5 -> {
                        return;
                    }
                    case 0 -> sair();
                    default -> System.out.println("Opção inválida.");
                }
            } catch (BancoException e) {
                System.out.println("Erro: " + e.getMessage());
            }
        }
    }

    private static void sacar(Conta conta) {
        double valor = lerDouble("Digite o valor para sacar: ");

        conta.sacar(valor);

        System.out.println("Saque realizado com sucesso.");
        System.out.printf("Saldo atual: R$ %.2f%n", conta.getSaldo());
    }

    private static void depositar(Conta conta) {
        double valor = lerDouble("Digite o valor para depositar: ");

        conta.depositar(valor);

        System.out.println("Depósito realizado com sucesso.");
        System.out.printf("Saldo atual: R$ %.2f%n", conta.getSaldo());
    }

    private static void transferir(Agencia agencia, Conta contaOrigem) {
        agencia.listarContas();

        if (agencia.getContas().size() < 2) {
            System.out.println("É necessário ter pelo menos duas contas na agência para transferir.");
            return;
        }

        int numeroContaDestino = lerInteiro("Digite o número da conta de destino: ");
        Conta contaDestino = agencia.buscarConta(numeroContaDestino);

        if (contaDestino == null) {
            System.out.println("Conta de destino inexistente.");
            return;
        }

        if (contaDestino == contaOrigem) {
            System.out.println("Não é possível transferir para a mesma conta.");
            return;
        }

        double valor = lerDouble("Digite o valor para transferir: ");

        contaOrigem.transferir(valor, contaDestino);

        System.out.println("Transferência realizada com sucesso.");
        System.out.printf("Saldo atual da conta origem: R$ %.2f%n", contaOrigem.getSaldo());
        System.out.printf("Saldo atual da conta destino: R$ %.2f%n", contaDestino.getSaldo());
    }

    private static int lerInteiro(String mensagem) {
        while (true) {
            try {
                System.out.print(mensagem);
                return Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Digite um número inteiro válido.");
            }
        }
    }

    private static double lerDouble(String mensagem) {
        while (true) {
            try {
                System.out.print(mensagem);
                return Double.parseDouble(scanner.nextLine().replace(",", "."));
            } catch (NumberFormatException e) {
                System.out.println("Digite um valor válido.");
            }
        }
    }

    private static void sair() {
        System.out.println("Sistema encerrado.");
        scanner.close();
        System.exit(0);
    }
}

    /**
        Conta c1 = new Conta("Fulano");
        IO.println(c1);
        Conta c2 = new Conta("1010-2", "Beltrano", 100);
        IO.println(c2);
        boolean r = false;

        try {
            r = c1.depositar(1);
            IO.println(r);
            IO.println(c1);
        } catch (Exception e) {
            IO.println(e.getMessage());
        }

        try {
            c1.sacar(2);
            IO.println(r);
            IO.println(c1);
        } catch (Exception e) {
           IO.println(e.getMessage());
        }            

        try {
            c1.sacar(-2);
            IO.println(r);
            IO.println(c1);
        } catch (Exception e) {
            IO.println(e.getMessage());
        }

        try {
            c1.sacar(1);
            IO.println(r);
            IO.println(c1);
        } catch (Exception e) {
            IO.println(e.getMessage());
        }

        try {
            r = c1.depositar(1000);
            IO.println(r);
            IO.println(c1);
        } catch (Exception e) {
            IO.println(e.getMessage());
        }

        try {
            c1.transferir(300, c2);
            IO.println(r);
            IO.println(c1);
            IO.println(c2);
        } catch (Exception e) {
            IO.println(e.getMessage());
        }

        try {
            c1.transferir(-300, c2);
            IO.println(r);
            IO.println(c1);
            IO.println(c2);
        } catch (Exception e) {
            IO.println(e.getMessage());
        }

        try {
            c1.transferir(800, c2);
            IO.println(r);
            IO.println(c1);
            IO.println(c2);
        } catch (Exception e) {
            IO.println(e.getMessage());
        }    

        IO.println("O resto da aplicacao continua funcionando.");      

    }
}
     */