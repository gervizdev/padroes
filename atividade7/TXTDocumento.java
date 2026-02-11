public class TXTDocumento implements Documento {
    private String conteudo;
    public TXTDocumento(String conteudo) { this.conteudo = conteudo; }
    @Override public void aceitar(Visitante visitante) { visitante.visitarTXT(this); }
    @Override public String getConteudo() { return conteudo; }
}
