public class Notificador {
    private EstrategiaEnvio estrategia;

    public Notificador(EstrategiaEnvio estrategia) {
        this.estrategia = estrategia;
    }

    public void setEstrategia(EstrategiaEnvio estrategia) {
        this.estrategia = estrategia;
    }

    public void notificar(String destino, String mensagem) {
        estrategia.enviar(destino, mensagem);
    }
}
