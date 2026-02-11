public class DesligarVentilador implements Comando {
    private Dispositivo dispositivo;

    public DesligarVentilador(Dispositivo dispositivo) { this.dispositivo = dispositivo; }

    @Override
    public void executar() { dispositivo.desligar(); }

    @Override
    public void desfazer() { dispositivo.ligar(); }
}
