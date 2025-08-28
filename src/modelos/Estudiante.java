package modelos;

public class Estudiante {

    private String nombre;
    private String matricula;
    private float promedio;

    public Estudiante(String nombre, String matricula, float promedio) {
        this.nombre = nombre;
        this.matricula = matricula;
        this.promedio = promedio;
    }

    public String estaAprobado(){

        if (promedio < 70) {

            return "El alumno " + nombre + " está reprobado";
        }
        else{

            return "El alumno " + nombre + " está aprobado";
        }
    }
}
