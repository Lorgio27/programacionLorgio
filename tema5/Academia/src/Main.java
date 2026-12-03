import Controller.Alumno;
import Controller.Asignatura;
import Controller.Profesor;

public class Main {
    public static void main(String[] args) {
        Asignatura asignatura = new Asignatura(1,"Programacion");
        asignatura.mostrarDatos();

        Alumno alumno = new Alumno();
        alumno.mostrarDatos();

        Profesor profesor = new Profesor();

    }
}