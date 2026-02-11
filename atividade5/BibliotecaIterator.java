import java.util.List;

public class BibliotecaIterator implements IteratorLivro {
    private List<Livro> livros;
    private int pos = 0;

    public BibliotecaIterator(List<Livro> livros) {
        this.livros = livros;
    }

    @Override
    public boolean hasNext() {
        return pos < livros.size();
    }

    @Override
    public Livro next() {
        return livros.get(pos++);
    }
}
