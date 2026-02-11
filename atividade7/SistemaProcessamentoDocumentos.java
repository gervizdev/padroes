public class SistemaProcessamentoDocumentos {
    public static void main(String[] args) {
        Documento pdf = new PDFDocumento("Conteúdo do documento PDF.");
        Documento docx = new DOCXDocumento("Conteúdo do documento DOCX.");
        Documento txt = new TXTDocumento("Conteúdo do documento TXT.");

        Visitante impressao = new ImpressaoVisitor();
        Visitante visualizacao = new VisualizacaoVisitor();

        System.out.println("Operação de Impressão:");
        pdf.aceitar(impressao);
        docx.aceitar(impressao);
        txt.aceitar(impressao);

        System.out.println("\nOperação de Visualização:");
        pdf.aceitar(visualizacao);
        docx.aceitar(visualizacao);
        txt.aceitar(visualizacao);
    }
}
