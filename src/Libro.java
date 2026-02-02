import java.util.Objects;

public class Libro extends Publicacion{
    private int isbn;

    public int getIsbn() {
        return isbn;
    }

    public void setIsbn(int isbn) {
        this.isbn = isbn;
    }

    public Libro(String titulo, Autor autor, int numPaginas, int valoracion, int isbn) {
        super(titulo, autor, numPaginas, valoracion);
        this.isbn = isbn;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Libro libro = (Libro) o;
        return isbn == libro.isbn && super.equals(libro);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(isbn);
    }

    @Override
    public String toString() {
        return "Libro{" +
                super.toString() +
                "isbn=" + isbn +
                '}';
    }

    void mostrarInfo(){
        System.out.println("Titulo " + getTitulo());
        System.out.println("Autor " + getAutor());
        System.out.println("Valoración " + getValoracion());
        System.out.println("ISBN --> " + isbn);
        // ...
    }
}

