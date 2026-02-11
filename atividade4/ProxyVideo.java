import java.util.HashSet;
import java.util.Set;

public class ProxyVideo implements Video {
    private VideoReal videoReal;
    private String nomeFilme;
    private Set<String> usuariosAutorizados;

    public ProxyVideo(String nomeFilme, Set<String> usuariosAutorizados) {
        this.nomeFilme = nomeFilme;
        this.usuariosAutorizados = usuariosAutorizados;
    }

    @Override
    public void carregar() {
        System.out.println("Proxy: carregamento adiado até requisição de usuário autorizado.");
    }

    @Override
    public void exibir(String usuario) {
        if (usuariosAutorizados.contains(usuario)) {
            if (videoReal == null) {
                videoReal = new VideoReal(nomeFilme);
            }
            videoReal.carregar();
            videoReal.exibir(usuario);
        } else {
            System.out.println("Acesso negado para " + usuario + ". Usuário não autenticado.");
        }
    }
}
