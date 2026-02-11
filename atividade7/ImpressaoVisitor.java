public class ImpressaoVisitor implements Visitante {
    @Override public void visitarPDF(PDFDocumento pdf) { System.out.println("Imprimindo: " + pdf.getConteudo()); }
    @Override public void visitarDOCX(DOCXDocumento docx) { System.out.println("Imprimindo: " + docx.getConteudo()); }
    @Override public void visitarTXT(TXTDocumento txt) { System.out.println("Imprimindo: " + txt.getConteudo()); }
}
