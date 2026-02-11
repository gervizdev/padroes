public class Pedido {
    private EstadoPedido estado;
    private String id;

    public Pedido(String id) {
        this.id = id;
        this.estado = new EstadoRecebido();
    }

    public void setEstado(EstadoPedido estado) { this.estado = estado; }
    public EstadoPedido getEstado() { return estado; }

    public void processar() {
        if (estado != null) {
            estado.processar(this);
        }
    }

    public String getId() { return id; }
}
