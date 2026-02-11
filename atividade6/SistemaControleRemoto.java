public class SistemaControleRemoto {
    public static void main(String[] args) {
        Dispositivo luz = new Dispositivo("Luz");
        Dispositivo ventilador = new Dispositivo("Ventilador");

        ControleRemoto controle = new ControleRemoto();

        controle.executarComando(new LigarLuz(luz));
        controle.executarComando(new LigarVentilador(ventilador));
        controle.executarComando(new DesligarLuz(luz));

        controle.desfazer(); // desfaz DesligarLuz -> liga luz
        controle.desfazer(); // desfaz LigarVentilador -> desliga ventilador
    }
}
