public class VisualizacaoVisitor implements Visitante {
    @Override public void visitarPDF(PDFDocumento pdf) { System.out.println("Visualizando: " + pdf.getConteudo()); }
    @Override public void visitarDOCX(DOCXDocumento docx) { System.out.println("Visualizando: " + docx.getConteudo()); }
    @Override public void visitarTXT(TXTDocumento txt) { System.out.println("Visualizando: " + txt.getConteudo()); }
}
