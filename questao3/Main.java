import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Filme filme = null;
        int opcao;

        do {
            System.out.println("\n--- Menu ---");
            System.out.println("1. Cadastrar um título");
            System.out.println("2. Exibir detalhes do título");
            System.out.println("3. Avaliar o título");
            System.out.println("4. Calcular média das avaliações");
            System.out.println("5. Encerrar programa");
            System.out.print("Escolha uma opção: ");
            opcao = sc.nextInt();
            sc.nextLine(); // limpar buffer

            switch(opcao) {
                case 1:
                    System.out.print("Digite o nome do filme: ");
                    String nome = sc.nextLine();
                    System.out.print("Digite o gênero do filme: ");
                    String genero = sc.nextLine();
                    System.out.print("Digite o ano de lançamento: ");
                    int ano = sc.nextInt();
                    System.out.print("Digite a duração em minutos: ");
                    int duracao = sc.nextInt();
                    filme = new Filme(nome, genero, ano, duracao);
                    System.out.println("Filme cadastrado com sucesso!");
                    break;

                case 2:
                    if (filme != null) {
                        filme.exibirDetalhes();
                    } else {
                        System.out.println("Nenhum filme cadastrado ainda.");
                    }
                    break;

                case 3:
                    if (filme != null) {
                        System.out.print("Digite sua avaliação (0 a 10): ");
                        int nota = sc.nextInt();
                        filme.avaliar(nota);
                    } else {
                        System.out.println("Nenhum filme cadastrado ainda.");
                    }
                    break;

                case 4:
                    if (filme != null) {
                        System.out.println("Média das avaliações: " + filme.calcularMediaAvaliacoes());
                    } else {
                        System.out.println("Nenhum filme cadastrado ainda.");
                    }
                    break;

                case 5:
                    System.out.println("Encerrando o programa...");
                    break;

                default:
                    System.out.println("Opção inválida! Tente novamente.");
            }

        } while (opcao != 5);

        sc.close();
    }
}
