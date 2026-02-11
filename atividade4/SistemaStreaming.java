import java.util.HashSet;
import java.util.Set;

public class SistemaStreaming {
    public static void main(String[] args) {
        Set<String> autorizados = new HashSet<>();
        autorizados.add("alice");
        autorizados.add("bob");

        Video video = new ProxyVideo("Matrix", autorizados);
        System.out.println("Tentativa de carregar (sem usuário):");
        video.carregar();

        System.out.println("\nTeste com usuário autenticado (primeira reprodução):");
        video.exibir("alice");

        System.out.println("\nTeste com usuário autenticado (segunda reprodução, sem recarregar):");
        video.exibir("alice");

        System.out.println("\nTeste com usuário não autenticado:");
        video.exibir("charlie");
    }
}
