public class Filme {
    // Atributos
    private String nome;
    private String genero;
    private int ano;
    private int duracao; // em minutos
    private int somaNotas;
    private int qtdAvaliacoes;

    // Construtor
    public Filme(String nome, String genero, int ano, int duracao) {
        this.nome = nome;
        this.genero = genero;
        this.ano = ano;
        this.duracao = duracao;
        this.somaNotas = 0;
        this.qtdAvaliacoes = 0;
    }

    public void exibirDetalhes() {
        System.out.println("Nome: " + nome);
        System.out.println("Gênero: " + genero);
        System.out.println("Ano de lançamento: " + ano);
        System.out.println("Duração: " + duracao + " minutos");
        if (qtdAvaliacoes > 0) {
            System.out.println("Média das avaliações: " + calcularMediaAvaliacoes());
        } else {
            System.out.println("Ainda não há avaliações.");
        }
    }

    public void avaliar(int nota) {
        if (nota >= 0 && nota <= 10) {
            somaNotas += nota;
            qtdAvaliacoes++;
            System.out.println("Avaliação registrada!");
        } else {
            System.out.println("Nota inválida! Digite um valor entre 0 e 10.");
        }
    }

    public double calcularMediaAvaliacoes() {
        if (qtdAvaliacoes == 0) {
            return 0;
        }
        return (double) somaNotas / qtdAvaliacoes;
    }
}
