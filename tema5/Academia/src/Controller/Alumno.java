package Controller;

import java.util.ArrayList;

public class Alumno {
    private String nombre;
    private String correo;
    private int dni;
    private ArrayList<Asignatura> asignatura;

    public Alumno() {
    }

    public Alumno(String nombre, String DNI, String correo) {
        this.nombre = nombre;
        this.dni = dni;
        this.correo = correo;
        this.asignatura = new ArrayList<>();
        this.asignatura.add(new Asignatura(1,"Programacion"));
        this.asignatura.add(new Asignatura(2,"Sistemas"));
    }

    public void mostrarDatos() {
        System.out.println("Nombre = "+ nombre);
        System.out.printf("correo = "+ correo);
        System.out.printf("dni = "+ dni);
        System.out.println("Asignatras matriculadas");
        asignatura.forEach(Asignatura::mostrarDatos);
    }

    public void mostrarAsignatura() {

    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getCorreo() {
        return correo;
    }

    public void setCorreo(String correo) {
        this.correo = correo;
    }

    public int getdni() {
        return dni;
    }

    public void setDNI(int dni) {
        this.dni = dni;
    }

    public ArrayList<Asignatura> getAsignatura() {
        return asignatura;
    }
    public void setAsignatura(ArrayList<Asignatura> asignatura) {
        this.asignatura = asignatura;
    }
}
