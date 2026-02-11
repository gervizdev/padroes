public class EstadoEntregue implements EstadoPedido {
    @Override
    public void processar(Pedido pedido) {
        System.out.println("Pedido entregue. Obrigado pela sua compra!");
        // estado final; não altera mais
    }
}
