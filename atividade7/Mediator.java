public interface Mediator {
    void registrar(Usuario u);
    void enviarMensagem(String de, String msg);
}
