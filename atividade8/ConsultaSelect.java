public class ConsultaSelect implements Expressao {
    @Override
    public void interpretar(Contexto contexto) {
        System.out.println("Resultados da consulta SELECT:");
        for (String registro : contexto.getDados()) {
            System.out.println(registro);
        }
    }
}
