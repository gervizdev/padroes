public class SistemaChat {
    public static void main(String[] args) {
        ChatMediator mediator = new ChatMediator();

        Usuario alice = new Usuario("Alice", mediator);
        Usuario bob = new Usuario("Bob", mediator);
        Usuario carol = new Usuario("Carol", mediator);

        alice.enviar("Olá, pessoal!");
        bob.enviar("Oi, Alice!");
        carol.enviar("Bom dia a todos!");
    }
}
