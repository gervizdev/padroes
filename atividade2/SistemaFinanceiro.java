public class SistemaFinanceiro {
    public static void main(String[] args) {
        // Simula diferentes partes do sistema solicitando conexão
        System.out.println("Solicitação 1: Módulo de Transações");
        ConexaoBD conexao1 = ConexaoBD.getInstance();
        conexao1.executarComando("INSERT INTO transacoes VALUES (1, 1000)");

        System.out.println("\nSolicitação 2: Módulo de Relatórios");
        ConexaoBD conexao2 = ConexaoBD.getInstance();
        conexao2.executarComando("SELECT * FROM relatorios");

        System.out.println("\nSolicitação 3: Módulo de Auditoria");
        ConexaoBD conexao3 = ConexaoBD.getInstance();
        conexao3.executarComando("UPDATE auditoria SET status='OK'");

        // Verifica se todas as instâncias são iguais
        System.out.println("\nVerificando instâncias:");
        System.out.println("conexao1 == conexao2? " + (conexao1 == conexao2));
        System.out.println("conexao2 == conexao3? " + (conexao2 == conexao3));
    }
}
