public class Dispositivo {
    private String nome;
    private boolean ligado = false;

    public Dispositivo(String nome) { this.nome = nome; }

    public void ligar() {
        ligado = true;
        System.out.println(nome + " ligado.");
    }

    public void desligar() {
        ligado = false;
        System.out.println(nome + " desligado.");
    }

    public boolean isLigado() { return ligado; }
}
