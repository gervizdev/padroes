import java.util.ArrayList;
import java.util.List;

public class ChatMediator implements Mediator {
    private List<Usuario> usuarios = new ArrayList<>();

    @Override
    public void registrar(Usuario u) { usuarios.add(u); }

    @Override
    public void enviarMensagem(String de, String msg) {
        for (Usuario u : usuarios) {
            if (!u.getNome().equals(de)) {
                u.receber(de, msg);
            }
        }
    }
}
