public interface DocumentoPrototype {
    DocumentoPrototype clonar();
    void setTitulo(String titulo);
    void setCorpo(String corpo);
    void adicionarClausula(String clausula);
    String imprimir();
}
