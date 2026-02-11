public class AtendenteSugestao extends AtendenteBase {
    @Override
    public void processar(Solicitacao s) {
        if ("sugestao".equalsIgnoreCase(s.getTipo())) {
            System.out.println("Atendente de Sugestão: " + s.getMensagem());
        } else {
            passarProximo(s);
        }
    }
}
