

// Interface comum para notificações
interface INotificacao {
    void enviar();
}

class NotificacaoEmail implements INotificacao {
    public void enviar() {
        System.out.println("Enviando notificação por E-mail");
    }
}
class NotificacaoSMS implements INotificacao {
    public void enviar() {
        System.out.println("Enviando notificação por SMS");
    }
}
class NotificacaoPush implements INotificacao {
    public void enviar() {
        System.out.println("Enviando notificação via Push");
    }
}

// Abstract Factory
interface NotificacaoFactory {
    INotificacao criarEmail();
    INotificacao criarSMS();
    INotificacao criarPush();
}

class NotificacaoFactoryImpl implements NotificacaoFactory {
    public INotificacao criarEmail() {
        return new NotificacaoEmail();
    }
    public INotificacao criarSMS() {
        return new NotificacaoSMS();
    }
    public INotificacao criarPush() {
        return new NotificacaoPush();
    }
}

public class TesteAbstractFactory {
    public static void main(String[] args) {
        NotificacaoFactory factory = new NotificacaoFactoryImpl();

        INotificacao email = factory.criarEmail();
        INotificacao sms = factory.criarSMS();
        INotificacao push = factory.criarPush();

        email.enviar();
        sms.enviar();
        push.enviar();
    }
}
