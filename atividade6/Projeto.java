import java.util.ArrayList;
import java.util.List;

public class Projeto implements Sujeito {
    private String nome;
    private List<Observador> observadores = new ArrayList<>();

    public Projeto(String nome) { this.nome = nome; }

    @Override
    public void registrar(Observador o) { observadores.add(o); }

    @Override
    public void remover(Observador o) { observadores.remove(o); }

    @Override
    public void notificar(String mensagem) {
        for (Observador o : observadores) {
            o.atualizar(nome, mensagem);
        }
    }

    public void atualizarProjeto(String descricaoMudanca) {
        System.out.println("Atualizando projeto: " + descricaoMudanca);
        notificar(descricaoMudanca);
    }
}
