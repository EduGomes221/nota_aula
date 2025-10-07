import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Digite o número da sua conta: ");
        String numero = sc.nextLine();
        System.out.print("Digite o nome do titular: ");
        String titular = sc.nextLine();
        ContaBancaria minhaConta = new ContaBancaria(numero, titular);

        // Conta de destino para transferências (exemplo)
        ContaBancaria contaDestino = new ContaBancaria("9999", "Maria");

        int opcao;

        do {
            System.out.println("\n=== MENU ===");
            System.out.println("1 - Consultar saldo");
            System.out.println("2 - Depositar");
            System.out.println("3 - Sacar");
            System.out.println("4 - Transferir");
            System.out.println("0 - Sair");
            System.out.print("Escolha uma opção: ");
            opcao = sc.nextInt();

            switch (opcao) {
                case 1:
                    minhaConta.consultarSaldo();
                    break;
                case 2:
                    System.out.print("Digite o valor para depósito: ");
                    double valorDeposito = sc.nextDouble();
                    minhaConta.depositar(valorDeposito);
                    break;
                case 3:
                    System.out.print("Digite o valor para saque: ");
                    double valorSaque = sc.nextDouble();
                    minhaConta.sacar(valorSaque);
                    break;
                case 4:
                    System.out.print("Digite o valor para transferência: ");
                    double valorTransferencia = sc.nextDouble();
                    minhaConta.transferir(valorTransferencia, contaDestino);
                    break;

                case 0:
                    System.out.println("Encerrando o sistema. Até logo!");
                    break;
                default:
                    System.out.println("Opção inválida!");
            }

        } while (opcao != 0);

        sc.close();
    }
}
