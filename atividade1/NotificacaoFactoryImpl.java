

public class NotificacaoFactoryImpl implements NotificacaoFactory {
    @Override
    public INotificacao criarEmail() { return new NotificacaoEmail(); }

    @Override
    public INotificacao criarSMS() { return new NotificacaoSMS(); }

    @Override
    public INotificacao criarPush() { return new NotificacaoPush(); }
}
