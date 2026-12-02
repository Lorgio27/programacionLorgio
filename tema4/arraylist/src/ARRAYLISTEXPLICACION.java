import java.util.ArrayList;
import java.util.Iterator;

public class ARRAYLISTEXPLICACION {
    {
ArrayList<Integer>arraylist = new ArrayList<Integer>(); // INTEGER sirve para identificar el tipo de dato que se mete y lo de now... siempre va
 arraylist.add (1);// SIRVE PARA ANADIR NUMEROS
 arraylist.add (2);
 arraylist.add (3);

arraylist.set(1,23); //SIRVE PARA CAMBIAR UN DATO EN LA POSICION DEL PRIMER NUMEROO (1 EN ESRE CASO)(,OBLIGATORIAMENTE SIEMPRE) Y EL NUMERO POR EL QUE QUIERAS CAMBIAR ALGO

arraylist.addFirst (4); //PARA PONERLO EL PRIMERO
arraylist.addLast (7); //PARA PONERLO EL SEGUNDO

arraylist.remove(1);//PARA BORRAR UN INDICE O EL DATO DE ESA POSICION

arraylist.contains(23); //PARA COMPROBAR SI ESRA EN MI LISTA

arraylist.indexOf(1); //COMPRUEBA QUE ALGO EXISTA ASI EN LA LISTA

//PARA RECORRER UN ARRAY USO EL FOREACH

for (Integer item : arraylist) {
    System.out.println(item);
}

//OTRO METODO ITERATOR MAS RECOMENDABLE PARA MODIFICAR LA LISTA

Iterator<Integer> iterator = arraylist.iterator();
while (iterator.hasNext()) {
    System.out.println(iterator.next());
}

System.out.println("ELEMENTOS "+arraylist);
System.out.println("ELEMENTO en posicion 1 "+arraylist.get(1));
System.out.println("Lista vaica?"+arraylist.isEmpty()); //POR SI ESTA VACIO


    }

}
