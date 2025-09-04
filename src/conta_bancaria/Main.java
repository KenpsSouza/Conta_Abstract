package conta_bancaria;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Criando contas
        Conta cc = new ContaCorrente("12345", "001", "João", 1000.0);
        Conta cp = new ContaPoupanca("67890", "002", "Maria", 500.0);
        Conta pj = new ContaPessoaJuridica("11223", "003", "Empresa X", 2000.0);

        Conta[] contas = {cc, cp, pj};

        while (true) {
            System.out.println("\n=== Menu de Operações ===");
            System.out.println("1. Consultar saldo");
            System.out.println("2. Depositar");
            System.out.println("3. Sacar");
            System.out.println("4. Exibir tarifa mensal");
            System.out.println("5. Sair");
            System.out.print("Escolha uma opção: ");
            int opcao = scanner.nextInt();

            if (opcao == 5) {
                System.out.println("Encerrando o sistema...");
                break;
            }

            System.out.println("\nEscolha a conta:");
            for (int i = 0; i < contas.length; i++) {
                System.out.println((i + 1) + ". " + contas[i].getClass().getSimpleName() + " - Titular: " + contas[i].getTitular());
            }
            System.out.print("Digite o número da conta: ");
            int contaEscolhida = scanner.nextInt();

            if (contaEscolhida < 1 || contaEscolhida > contas.length) {
                System.out.println("Conta inválida!");
                continue;
            }

            Conta conta = contas[contaEscolhida - 1];

            switch (opcao) {
                case 1:
                    conta.exibirSaldo();
                    break;
                case 2:
                    System.out.print("Digite o valor para depósito: ");
                    double valorDeposito = scanner.nextDouble();
                    conta.depositar(valorDeposito);
                    break;
                case 3:
                    System.out.print("Digite o valor para saque: ");
                    double valorSaque = scanner.nextDouble();
                    conta.sacar(valorSaque);
                    break;
                case 4:
                    System.out.println("Tarifa mensal: R$ " + conta.calcularTarifaMensal());
                    break;
                default:
                    System.out.println("Opção inválida!");
            }
        }

        scanner.close();
    }
}
