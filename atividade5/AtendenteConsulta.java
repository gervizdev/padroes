public class AtendenteConsulta extends AtendenteBase {
    @Override
    public void processar(Solicitacao s) {
        if ("consulta".equalsIgnoreCase(s.getTipo())) {
            System.out.println("Atendente de Consulta: " + s.getMensagem());
        } else {
            passarProximo(s);
        }
    }
}
