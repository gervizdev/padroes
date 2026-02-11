public class Director {
    public void construirRelatorioBasico(RelatorioBuilder builder, String titulo, String corpo) {
        builder.adicionarTitulo(titulo);
        builder.adicionarCorpo(corpo);
    }

    public void construirRelatorioCompleto(RelatorioBuilder builder, String titulo, String corpo, String graficos, String rodape) {
        builder.adicionarTitulo(titulo);
        builder.adicionarCorpo(corpo);
        builder.adicionarGraficos(graficos);
        builder.adicionarRodape(rodape);
    }
}
