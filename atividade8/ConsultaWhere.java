import java.util.HashMap;
import java.util.Map;

public class ConsultaWhere implements Expressao {
    private String chave;
    private String valor;

    public ConsultaWhere(String chave, String valor) {
        this.chave = chave;
        this.valor = valor;
    }

    @Override
    public void interpretar(Contexto contexto) {
        System.out.println("Resultados da consulta WHERE:");
        for (String registro : contexto.getDados()) {
            Map<String,String> mapa = parseRegistro(registro);
            String v = mapa.get(chave);
            if (v != null && v.equalsIgnoreCase(valor)) {
                System.out.println(registro);
            }
        }
    }

    private Map<String,String> parseRegistro(String registro) {
        Map<String,String> mapa = new HashMap<>();
        String[] partes = registro.split(";");
        for (String p : partes) {
            String[] kv = p.split(":");
            if (kv.length == 2) mapa.put(kv[0], kv[1]);
        }
        return mapa;
    }
}
