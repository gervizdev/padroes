public class SistemaGerenciamentoPedido {
    public static void main(String[] args) {
        Pedido pedido = new Pedido("P123");

        pedido.processar(); // Recebido -> Processando
        pedido.processar(); // Processando -> Enviado
        pedido.processar(); // Enviado -> Entregue
        pedido.processar(); // Entregue (final)
    }
}
