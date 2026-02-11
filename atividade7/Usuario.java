public class Usuario {
    private String nome;
    private Mediator mediator;

    public Usuario(String nome, Mediator mediator) { this.nome = nome; this.mediator = mediator; mediator.registrar(this); }

    public String getNome() { return nome; }

    public void enviar(String mensagem) {
        System.out.println(nome + " enviou: " + mensagem);
        mediator.enviarMensagem(nome, mensagem);
    }

    public void receber(String de, String mensagem) {
        System.out.println(nome + " recebeu: " + mensagem);
    }
}
