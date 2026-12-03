import java.util.ArrayList;

public class ejerciciocasa1 {
    public static void main(String[] args) {
/*
Ejercicio: Lista de juegos pendientes
Crea un programa que permita gestionar una lista de videojuegos pendientes usando un ArrayList.

El programa mostrará un menú con estas opciones:
1. Añadir un juego.
2. Mostrar todos los juegos, numerados desde el 1.
3. Buscar un juego por su nombre.
4. Cambiar el nombre de un juego indicando su número.
5. Eliminar un juego indicando su número.
6. Mostrar cuántos juegos hay en la lista.
7. Salir.
Requisitos:
- La lista debe poder crecer y reducirse mientras se usa el programa.
- La búsqueda debe ignorar mayúsculas y minúsculas.
- Si se indica un número que no corresponde a ningún juego, se debe mostrar un mensaje y no modificar la lista.
- Si se intenta buscar en una lista vacía, debe indicarse que no hay juegos guardados.
- Al elegir salir, el programa termina.
 */
    ArrayList<Juegos> juegos = new ArrayList<Juegos>();
        mostrarMenu();
    }
    public static void mostrarMenu(){
        System.out.println("menu");
        System.out.println("1. Añadir un juego.\n" +
                "2. Mostrar todos los juegos, numerados desde el 1.\n" +
                "3. Buscar un juego por su nombre.\n" +
                "4. Cambiar el nombre de un juego indicando su número.\n" +
                "5. Eliminar un juego indicando su número.\n" +
                "6. Mostrar cuántos juegos hay en la lista.\n" +
                "7. Salir.");
    }
}
