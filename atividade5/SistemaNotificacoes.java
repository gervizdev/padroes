public class SistemaNotificacoes {
    public static void main(String[] args) {
        Notificador notificador = new Notificador(new EnvioEmail());
        notificador.notificar("usuario@example.com", "Olá! Este é um e-mail de teste.");

        notificador.setEstrategia(new EnvioSMS());
        notificador.notificar("+5511999999999", "Olá! Este é um SMS de teste.");

        notificador.setEstrategia(new EnvioPush());
        notificador.notificar("usuario123", "Olá! Esta é uma notificação push de teste.");
    }
}
