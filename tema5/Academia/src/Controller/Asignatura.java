package Controller;

public class Asignatura {
    private int id;
    private String nombre;
    private int edad;
    private double calificacion;

    public Asignatura() {
    }

    public Asignatura(int id, String nombre) {
        this.id = id;
        this.nombre = nombre;
    }

    public void mostrarDatos() {
        System.out.printf("ID: %d Nombre: %s%n",getId(),getNombre());
    }

    public double getCalificacion() {
        return calificacion;
    }

    public void setCalificacion(double calificacion) {
        this.calificacion = calificacion;
    }

    public int getEdad() {
        return edad;
    }

    public void setEdad(int edad) {
        this.edad = edad;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }
}
