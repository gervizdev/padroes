public class EstadoProcessando implements EstadoPedido {
    @Override
    public void processar(Pedido pedido) {
        System.out.println("Pedido está em processamento. Preparando para envio...");
        pedido.setEstado(new EstadoEnviado());
    }
}
