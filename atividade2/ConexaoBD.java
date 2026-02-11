public class ConexaoBD {
    private static ConexaoBD instancia;

    // Simula o estado da conexão
    private boolean conectada;

    // Construtor privado para evitar instâncias externas
    private ConexaoBD() {
        System.out.println("Conexão com o banco de dados criada.");
        conectada = true;
    }

    // Método público para obter a instância única
    public static ConexaoBD getInstance() {
        if (instancia == null) {
            instancia = new ConexaoBD();
        } else {
            System.out.println("Conexão já existente, reutilizando instância.");
        }
        return instancia;
    }

    // Simula uma operação no banco de dados
    public void executarComando(String comando) {
        if (conectada) {
            System.out.println("Executando comando: " + comando);
        } else {
            System.out.println("Conexão não está ativa.");
        }
    }
}
