

public class NotificacaoEmail implements INotificacao {
    @Override
    public void enviar() {
        System.out.println("Enviando notificação por E-mail");
    }
}