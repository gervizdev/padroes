import java.util.ArrayList;
import java.util.List;

public class Contexto {
    private List<String> dados = new ArrayList<>();

    public Contexto() {
        // dados no formato chave:valor;chave:valor
        dados.add("produto:camiseta;preco:29.99");
        dados.add("produto:calça;preco:49.99");
        dados.add("produto:boné;preco:15.00");
        dados.add("produto:calça;preco:59.99");
    }

    public List<String> getDados() { return dados; }
}
