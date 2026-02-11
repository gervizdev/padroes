import java.util.ArrayList;
import java.util.List;

public class Pasta implements ComponenteArquivo {
    private String nome;
    private List<ComponenteArquivo> componentes = new ArrayList<>();

    public Pasta(String nome) {
        this.nome = nome;
    }

    @Override
    public void exibir(String identacao) {
        System.out.println(identacao + "Pasta: " + nome);
        for (ComponenteArquivo componente : componentes) {
            componente.exibir(identacao + "  ");
        }
    }

    @Override
    public void remover(ComponenteArquivo componente) {
        componentes.remove(componente);
    }

    @Override
    public void adicionar(ComponenteArquivo componente) {
        componentes.add(componente);
    }
}
