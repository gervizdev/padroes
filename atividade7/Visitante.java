public interface Visitante {
    void visitarPDF(PDFDocumento pdf);
    void visitarDOCX(DOCXDocumento docx);
    void visitarTXT(TXTDocumento txt);
}
