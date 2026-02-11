import java.util.ArrayList;
import java.util.List;

public class Contrato implements DocumentoPrototype {
    private String titulo;
    private String corpo;
    private List<String> clausulas = new ArrayList<>();

    public Contrato(String titulo, String corpo) {
        this.titulo = titulo;
        this.corpo = corpo;
    }

    @Override
    public DocumentoPrototype clonar() {
        Contrato copia = new Contrato(titulo, corpo);
        copia.clausulas = new ArrayList<>(this.clausulas);
        return copia;
    }

    @Override public void setTitulo(String titulo) { this.titulo = titulo; }
    @Override public void setCorpo(String corpo) { this.corpo = corpo; }
    @Override public void adicionarClausula(String clausula) { this.clausulas.add(clausula); }

    @Override
    public String imprimir() {
        StringBuilder sb = new StringBuilder();
        sb.append("Contrato: ").append(titulo).append("\n");
        sb.append(corpo).append("\n");
        for (String c : clausulas) sb.append("- ").append(c).append("\n");
        return sb.toString();
    }
}
