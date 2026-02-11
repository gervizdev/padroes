import java.util.Stack;

public class Editor {
    private DocumentoTexto documento;
    private Stack<Memento> historico = new Stack<>();

    public Editor(DocumentoTexto documento) { this.documento = documento; }

    public void editar(String novoConteudo) {
        historico.push(documento.salvar());
        documento.setConteudo(novoConteudo);
        System.out.println("Conteúdo do Documento: " + documento.getConteudo());
    }

    public void desfazer() {
        if (historico.isEmpty()) {
            documento.setConteudo("");
            System.out.println("Conteúdo do Documento:");
        } else {
            Memento m = historico.pop();
            documento.restaurar(m);
            System.out.println("Conteúdo do Documento: " + documento.getConteudo());
        }
    }
}
