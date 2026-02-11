public class LigarVentilador implements Comando {
    private Dispositivo dispositivo;

    public LigarVentilador(Dispositivo dispositivo) { this.dispositivo = dispositivo; }

    @Override
    public void executar() { dispositivo.ligar(); }

    @Override
    public void desfazer() { dispositivo.desligar(); }
}
