import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("=== Cálculo da Folha de Pagamento ===");

        System.out.println("Digite o seu nome: ");
        String matricula = sc.nextLine();

        System.out.println("Digite a sua matrícula: ");
        String nome = sc.nextLine();

        System.out.println("Digite o salário bruto (Em R$: )");
        double salarioBruto = sc.nextDouble();

        Funcionario f = new Funcionario(matricula, nome, salarioBruto);
        f.exibirContracheque();

        sc.close();
    }
}