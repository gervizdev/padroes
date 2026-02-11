public class ObservadorUsuario implements Observador {
    private String nome;

    public ObservadorUsuario(String nome) { this.nome = nome; }

    @Override
    public void atualizar(String projetoNome, String mensagem) {
        System.out.println(nome + " recebeu notificação: O projeto '" + projetoNome + "' foi atualizado: " + mensagem);
    }
}
