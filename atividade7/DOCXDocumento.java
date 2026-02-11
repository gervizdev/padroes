public class DOCXDocumento implements Documento {
    private String conteudo;
    public DOCXDocumento(String conteudo) { this.conteudo = conteudo; }
    @Override public void aceitar(Visitante visitante) { visitante.visitarDOCX(this); }
    @Override public String getConteudo() { return conteudo; }
}
