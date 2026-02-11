public interface RelatorioBuilder {
    void adicionarTitulo(String titulo);
    void adicionarCorpo(String corpo);
    void adicionarGraficos(String graficos);
    void adicionarRodape(String rodape);
    Relatorio getRelatorio();
}
