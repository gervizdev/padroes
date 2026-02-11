public class PDFDocumento implements Documento {
    private String conteudo;
    public PDFDocumento(String conteudo) { this.conteudo = conteudo; }
    @Override public void aceitar(Visitante visitante) { visitante.visitarPDF(this); }
    @Override public String getConteudo() { return conteudo; }
}
