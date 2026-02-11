public class GerenciamentoArquivos {
    public static void main(String[] args) {
        Pasta raiz = new Pasta("Raiz");
        Pasta documentos = new Pasta("Documentos");
        Pasta imagens = new Pasta("Imagens");

        Arquivo arquivo1 = new Arquivo("contrato.pdf");
        Arquivo arquivo2 = new Arquivo("foto.jpg");
        Arquivo arquivo3 = new Arquivo("resumo.txt");

        documentos.adicionar(arquivo1);
        documentos.adicionar(arquivo3);
        imagens.adicionar(arquivo2);

        raiz.adicionar(documentos);
        raiz.adicionar(imagens);

        System.out.println("Estrutura inicial:");
        raiz.exibir("");

        System.out.println("\nRemovendo 'resumo.txt' dos Documentos:");
        documentos.remover(arquivo3);
        raiz.exibir("");
    }
}
