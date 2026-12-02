import java.util.ArrayList;
import java.util.Scanner;

public class arraylistcasa1 {
    void main() {
       ArrayList<String> productos = new ArrayList<String>();
       int opcion;
        Scanner lector = new Scanner(System.in);

       do {mostrarMenu();
       opcion = lector.nextInt();
        elegiropcion(opcion, productos,lector);

       }while(opcion !=5 );
    }
    public void mostrarMenu(){
        System.out.println(" 1.Anadir productos\n 2.Mostrar productos \n 3.Eliminar producto \n 4.Eliminar todos los productos \n 5.Salir");

    }

    public void elegiropcion(int opcion,  ArrayList<String> productos, Scanner lector){

            switch(opcion){
                case 1->{}
                case 2->{}
                case 3->{}
                case 4->{}
                case 5->{
                    System.out.println("Saliendo");}
                default -> System.out.println("Opcion no valida");}
    }

    public void anadirproducto(ArrayList<String> productos, Scanner lector){

    }
    public void MOstrarlista() {
        ArrayList<String> productos = new ArrayList<String>();

    }
}
