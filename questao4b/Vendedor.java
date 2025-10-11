import java.util.ArrayList;
import java.util.List;

public class Vendedor {
    private String nome;
    private String matricula;
    private List<Pedido> pedidosEmitidos;
    public Vendedor(String nome, String matricula) {
        this.nome = nome;
        this.matricula = matricula;
        this.pedidosEmitidos = new ArrayList<>();
    }

    public String getNome() {
        return nome;
    }

    public String getMatricula() {
        return matricula;
    }

    public void emitirPedido(Pedido pedido) {
        pedidosEmitidos.add(pedido);
    }

    public List<Pedido> getPedidosEmitidos() {
        return pedidosEmitidos;
    }

    @Override
    public String toString() {
        return "Vendedor: " + nome + " | Matrícula: " + matricula;
    }
}
