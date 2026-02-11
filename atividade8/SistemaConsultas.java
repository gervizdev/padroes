public class SistemaConsultas {
    public static void main(String[] args) {
        Contexto contexto = new Contexto();

        Expressao select = new ConsultaSelect();
        select.interpretar(contexto);

        System.out.println();

        Expressao where = new ConsultaWhere("produto", "calça");
        where.interpretar(contexto);
    }
}
