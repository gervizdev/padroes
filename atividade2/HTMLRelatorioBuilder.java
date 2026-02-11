public class HTMLRelatorioBuilder implements RelatorioBuilder {
    private Relatorio relatorio = new Relatorio("HTML");

    @Override public void adicionarTitulo(String titulo) { relatorio.adicionarSecao("<h1>" + titulo + "</h1>"); }
    @Override public void adicionarCorpo(String corpo) { relatorio.adicionarSecao("<p>" + corpo + "</p>"); }
    @Override public void adicionarGraficos(String graficos) { relatorio.adicionarSecao("<div class=\"graficos\">" + graficos + "</div>"); }
    @Override public void adicionarRodape(String rodape) { relatorio.adicionarSecao("<footer>" + rodape + "</footer>"); }
    @Override public Relatorio getRelatorio() { return relatorio; }
}
