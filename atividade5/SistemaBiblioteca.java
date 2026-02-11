public class SistemaBiblioteca {
    public static void main(String[] args) {
        Biblioteca b = new Biblioteca();
        b.adicionarLivro(new Livro("1984", "George Orwell"));
        b.adicionarLivro(new Livro("O Senhor dos Anéis", "J.R.R. Tolkien"));
        b.adicionarLivro(new Livro("Dom Casmurro", "Machado de Assis"));

        IteratorLivro it = b.criarIterator();
        while (it.hasNext()) {
            System.out.println(it.next());
        }
    }
}
