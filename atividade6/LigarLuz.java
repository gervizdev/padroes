public class LigarLuz implements Comando {
    private Dispositivo dispositivo;

    public LigarLuz(Dispositivo dispositivo) { this.dispositivo = dispositivo; }

    @Override
    public void executar() { dispositivo.ligar(); }

    @Override
    public void desfazer() { dispositivo.desligar(); }
}
