package modelos;

public class Libro {

    private String titulo;
    private String autor;
    private int numPaginas;

    public Libro(String titulo, String autor, int numPaginas) {
        this.titulo = titulo;
        this.autor = autor;
        this.numPaginas = numPaginas;
    }

    public String descripcion(){

        return "Título del libro: " + titulo + "\nAutor: " + autor + "\nPáginas: " + numPaginas;
    }
}
