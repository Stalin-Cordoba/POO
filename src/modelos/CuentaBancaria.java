package modelos;

public class CuentaBancaria {

    private String titular;
    private double saldo;

    public CuentaBancaria(String titular, double saldo) {
        this.titular = titular;
        this.saldo = saldo; //Nota: El saldo es en dólares
    }

    public String getTitular() {
        return titular;
    }

    public double getSaldo() {
        return saldo;
    }

    public double agregarDinero(double cantidad){

        System.out.println("\nSe transfirió: " + cantidad + " dólares");

        return saldo += cantidad;
    }

    public double retirarDinero(double cantidad){

        System.out.println("\nSe retiró: " + cantidad + " dólares");

        return saldo -= cantidad;
    }
}
