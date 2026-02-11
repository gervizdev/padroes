public class DesligarLuz implements Comando {
    private Dispositivo dispositivo;

    public DesligarLuz(Dispositivo dispositivo) { this.dispositivo = dispositivo; }

    @Override
    public void executar() { dispositivo.desligar(); }

    @Override
    public void desfazer() { dispositivo.ligar(); }
}
