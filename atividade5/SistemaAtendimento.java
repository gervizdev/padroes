public class SistemaAtendimento {
    public static void main(String[] args) {
        Atendente consulta = new AtendenteConsulta();
        Atendente reclamacao = new AtendenteReclamacao();
        Atendente sugestao = new AtendenteSugestao();

        consulta.setProximo(reclamacao);
        reclamacao.setProximo(sugestao);

        Solicitacao s1 = new Solicitacao("consulta", "Qual é o horário de funcionamento?");
        Solicitacao s2 = new Solicitacao("reclamacao", "O produto veio danificado.");
        Solicitacao s3 = new Solicitacao("sugestao", "Sugiro que aumentem o horário de atendimento.");
        Solicitacao s4 = new Solicitacao("outro", "Outra solicitação sem responsável.");

        consulta.processar(s1);
        consulta.processar(s2);
        consulta.processar(s3);
        consulta.processar(s4);
    }
}
