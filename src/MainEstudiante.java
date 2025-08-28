import modelos.Estudiante;

public class MainEstudiante {

    public static void main(String[] args) {

        Estudiante alumno1 = new Estudiante("Jorge", "2do año", 78.6f);
        Estudiante alumno2 = new Estudiante("Fernando", "3er año", 65.2f);
        Estudiante alumno3 = new Estudiante("Kenny", "1er año", 90.3f);

        System.out.println(alumno1.estaAprobado());
        System.out.println(alumno2.estaAprobado());
        System.out.println(alumno3.estaAprobado());
    }
}
