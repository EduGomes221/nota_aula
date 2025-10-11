public class Main {
    public static void main(String[] args) {
        // Criando clientes
        Cliente cliente1 = new Cliente("Maria Silva", "123.456.789-00");
        Cliente cliente2 = new Cliente("João Souza", "987.654.321-00");

        // Criando vendedores
        Vendedor vendedor1 = new Vendedor("Carlos Santos", "V001");
        Vendedor vendedor2 = new Vendedor("Ana Lima", "V002");

        // Criando pedidos
        Pedido pedido1 = new Pedido(1001, 250.00, cliente1, vendedor1);
        Pedido pedido2 = new Pedido(1002, 180.50, cliente1, vendedor2);
        Pedido pedido3 = new Pedido(1003, 350.00, cliente2, vendedor1);

        // Exibindo informações
        System.out.println(pedido1);
        System.out.println(pedido2);
        System.out.println(pedido3);

        // Exibindo pedidos de um cliente
        System.out.println("\nPedidos do cliente " + cliente1.getNome() + ":");
        for (Pedido p : cliente1.getPedidos()) {
            System.out.println(p);
        }

        // Exibindo pedidos de um vendedor
        System.out.println("\nPedidos emitidos pelo vendedor " + vendedor1.getNome() + ":");
        for (Pedido p : vendedor1.getPedidosEmitidos()) {
            System.out.println(p);
        }
    }
}
