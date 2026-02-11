public class Arquivo implements ComponenteArquivo {
    private String nome;

    public Arquivo(String nome) {
        this.nome = nome;
    }

    @Override
    public void exibir(String identacao) {
        System.out.println(identacao + "Arquivo: " + nome);
    }

    @Override
    public void remover(ComponenteArquivo componente) {
        // Não faz nada, pois arquivo não contém outros componentes
    }

    @Override
    public void adicionar(ComponenteArquivo componente) {
        // Não faz nada, pois arquivo não contém outros componentes
    }
}
