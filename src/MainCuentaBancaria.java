import modelos.CuentaBancaria;

public class MainCuentaBancaria {

    public static void main(String[] args) {

        CuentaBancaria miCuenta = new CuentaBancaria("Stalin Córdoba", 1000.00);

        //Antes de la transferencia de saldo

        System.out.println("Titular: " + miCuenta.getTitular());
        System.out.println("Saldo: " + miCuenta.getSaldo());

        //Después de la transferencia de saldo

        miCuenta.agregarDinero(300.00);

        System.out.println("\nTitular: " + miCuenta.getTitular());
        System.out.println("Saldo: " + miCuenta.getSaldo());

        //Después de la retirada de saldo

        miCuenta.retirarDinero(690.00);

        System.out.println("\nTitular: " + miCuenta.getTitular());
        System.out.println("Saldo: " + miCuenta.getSaldo());
    }
}
