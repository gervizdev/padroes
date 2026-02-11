public class SistemaRelatorios {
    public static void main(String[] args) {
        Director director = new Director();

        RelatorioBuilder pdfBuilder = new PDFRelatorioBuilder();
        director.construirRelatorioCompleto(pdfBuilder, "Relatório Financeiro", "Dados do corpo", "Gráfico 1", "Empresa XYZ");
        System.out.println(pdfBuilder.getRelatorio());

        RelatorioBuilder htmlBuilder = new HTMLRelatorioBuilder();
        director.construirRelatorioBasico(htmlBuilder, "Resumo", "Resumo dos dados");
        System.out.println(htmlBuilder.getRelatorio());

        RelatorioBuilder wordBuilder = new WordRelatorioBuilder();
        director.construirRelatorioCompleto(wordBuilder, "Relatório Anual", "Conteúdo anual", "Gráfico anual", "Rodapé anual");
        System.out.println(wordBuilder.getRelatorio());
    }
}
