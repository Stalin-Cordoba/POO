package modelos;

public class Coche {

    private String marca;
    private String modelo;
    private int year;

    public Coche(String marca, String modelo, int year) {
        this.marca = marca;
        this.modelo = modelo;
        this.year = year;
    }

    public String mostrarInfo(){

        return "Marca: " + marca + "\nModelo: " + modelo + "\nAño:" + year;
    }
}
