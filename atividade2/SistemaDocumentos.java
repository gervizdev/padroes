public class SistemaDocumentos {
    public static void main(String[] args) {
        Contrato base = new Contrato("Contrato Padrão", "Cláusulas gerais do contrato.");
        base.adicionarClausula("Prazo: 12 meses");
        base.adicionarClausula("Pagamento mensal");

        System.out.println("Contrato base:\n" + base.imprimir());

        Contrato copia1 = (Contrato) base.clonar();
        copia1.setTitulo("Contrato Cliente A");
        copia1.adicionarClausula("Cláusula específica A");

        Contrato copia2 = (Contrato) base.clonar();
        copia2.setTitulo("Contrato Cliente B");
        copia2.setCorpo("Contrato adaptado para Cliente B.");
        copia2.adicionarClausula("Cláusula específica B");

        System.out.println("Contrato copia1:\n" + copia1.imprimir());
        System.out.println("Contrato copia2:\n" + copia2.imprimir());

        System.out.println("Verificando que o contrato base não foi alterado:\n" + base.imprimir());
    }
}
