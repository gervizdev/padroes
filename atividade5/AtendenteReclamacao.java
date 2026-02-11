public class AtendenteReclamacao extends AtendenteBase {
    @Override
    public void processar(Solicitacao s) {
        if ("reclamacao".equalsIgnoreCase(s.getTipo())) {
            System.out.println("Atendente de Reclamação: " + s.getMensagem());
        } else {
            passarProximo(s);
        }
    }
}
