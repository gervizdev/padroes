public class SistemaNotificacao {
    public static void main(String[] args) {
        Projeto projeto = new Projeto("Desenvolvimento de Software");

        Observador alice = new ObservadorUsuario("Alice");
        Observador bob = new ObservadorUsuario("Bob");

        projeto.registrar(alice);
        projeto.registrar(bob);

        projeto.atualizarProjeto("Adicionadas novas funcionalidades ao sistema.");

        projeto.remover(alice);

        projeto.atualizarProjeto("Correção de bugs realizados.");
    }
}
