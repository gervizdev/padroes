public class SistemaEditorTexto {
    public static void main(String[] args) {
        DocumentoTexto doc = new DocumentoTexto();
        Editor editor = new Editor(doc);

        editor.editar("Versão 1 do documento.");
        editor.editar("Versão 2 do documento.");
        editor.editar("Versão 3 do documento.");

        editor.desfazer();
        editor.desfazer();
        editor.desfazer();
        editor.desfazer();
    }
}
