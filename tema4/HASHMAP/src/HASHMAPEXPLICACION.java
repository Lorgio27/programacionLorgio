import java.util.HashMap;

public class HASHMAPEXPLICACION {
    public static void main(String[] args) {
        HashMap <String,Integer> hashmap =new HashMap<>(); // CREAR UN HASHMAP

        //METER COSAS EN UNA HASHMAP
        hashmap.put("Alberto",15); //El nombre es la clave con la que lo busco porque no es indexado y el valor 15
        hashmap.put("Benito",20);//NO SE PUEDE REPETIR CLAVES, si pongo 2 veces fernando SE QUEDA EL ULTIMO
        hashmap.put("Carlos",30);

//PEDIR EL VALOR DE ALGO CON UNA KEY
        hashmap.get("Alberto"); //alberto es la key y me dara el valor asociado a la key

//PARA MODIFICAR VALE CON PONER UN HASHMAP.PUT OTRA VEZ, LA CLAVE Y EL VALOR
        hashmap.put("Alberto",42);

//PARA COMPROBAR SI ESTA LA CLAVE, PONEMOS .CONTAINSVALUE(el valor)
        hashmap.containsKey("Benito");//COMPROBAMOS SI ESTA LA CLAVE
        hashmap.containsValue(34);//COMPROBAMOS SI ESTA ESTE VALOR

//RECORRER UN HASHMAP
        for (String clave : hashmap.keySet());//COMO NOS DEVUELVES CLAVES ponemos de nombre clave
        System.out.println ();

    }
}
