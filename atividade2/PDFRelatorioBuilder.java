public class PDFRelatorioBuilder implements RelatorioBuilder {
    private Relatorio relatorio = new Relatorio("PDF");

    @Override public void adicionarTitulo(String titulo) { relatorio.adicionarSecao("Título: " + titulo); }
    @Override public void adicionarCorpo(String corpo) { relatorio.adicionarSecao("Corpo (PDF): " + corpo); }
    @Override public void adicionarGraficos(String graficos) { relatorio.adicionarSecao("Gráficos (PDF): " + graficos); }
    @Override public void adicionarRodape(String rodape) { relatorio.adicionarSecao("Rodapé: " + rodape); }
    @Override public Relatorio getRelatorio() { return relatorio; }
}
