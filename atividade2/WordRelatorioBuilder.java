public class WordRelatorioBuilder implements RelatorioBuilder {
    private Relatorio relatorio = new Relatorio("Word");

    @Override public void adicionarTitulo(String titulo) { relatorio.adicionarSecao("[Título] " + titulo); }
    @Override public void adicionarCorpo(String corpo) { relatorio.adicionarSecao("[Corpo] " + corpo); }
    @Override public void adicionarGraficos(String graficos) { relatorio.adicionarSecao("[Gráficos] " + graficos); }
    @Override public void adicionarRodape(String rodape) { relatorio.adicionarSecao("[Rodapé] " + rodape); }
    @Override public Relatorio getRelatorio() { return relatorio; }
}
