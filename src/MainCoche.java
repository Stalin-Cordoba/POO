import modelos.Coche;

public class MainCoche {

    public static void main(String[] args) {

        Coche miCarro = new Coche("Toyota", "Corolla", 2023);

        System.out.println(miCarro.mostrarInfo());
    }
}