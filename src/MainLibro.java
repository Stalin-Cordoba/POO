import modelos.Libro;

public class MainLibro {

    public static void main(String[] args) {

        Libro libroFavorito = new Libro("1984", "George Orwell", 326);

        System.out.println("INFORMACIÓN DEL LIBRO:\n");
        System.out.println(libroFavorito.descripcion());
    }
}
