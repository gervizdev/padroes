

public interface NotificacaoFactory {
    INotificacao criarEmail();
    INotificacao criarSMS();
    INotificacao criarPush();
}