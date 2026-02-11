import java.util.Stack;

public class ControleRemoto {
    private Stack<Comando> historico = new Stack<>();

    public void executarComando(Comando comando) {
        comando.executar();
        historico.push(comando);
    }

    public void desfazer() {
        if (!historico.isEmpty()) {
            Comando cmd = historico.pop();
            cmd.desfazer();
        }
    }
}
