import java.util.ArrayList;
import java.util.List;

public class Relatorio {
    private String formato;
    private List<String> secoes = new ArrayList<>();

    public Relatorio(String formato) { this.formato = formato; }

    public void adicionarSecao(String secao) { secoes.add(secao); }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Relatório (" + formato + "):\n");
        for (String s : secoes) sb.append(s).append("\n");
        return sb.toString();
    }
}
