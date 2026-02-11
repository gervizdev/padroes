public class VideoReal implements Video {
    private String nomeFilme;
    private boolean carregado = false;

    public VideoReal(String nomeFilme) {
        this.nomeFilme = nomeFilme;
    }

    @Override
    public void carregar() {
        if (!carregado) {
            System.out.println("Carregando filme: " + nomeFilme);
            try { Thread.sleep(200); } catch (InterruptedException e) { Thread.currentThread().interrupt(); }
            carregado = true;
        }
    }

    @Override
    public void exibir(String usuario) {
        if (!carregado) {
            System.out.println("Filme não carregado. Carregando agora...");
            carregar();
        }
        System.out.println(usuario + " está assistindo: " + nomeFilme);
    }
}
