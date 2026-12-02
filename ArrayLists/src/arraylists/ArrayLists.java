
package arraylists;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;

public class ArrayLists {

    public static void main(String[] args) {
        List<Persona> listaArray = new ArrayList<Persona>();
        listaArray.add(new Persona(1,"luisina",30));
        listaArray.add(new Persona(2,"Gabriel",30));
        listaArray.add(new Persona(3,"Ibra",9));
        listaArray.add(new Persona(4,"TodoCode",2));
        
        LinkedList<Persona> listaLinked = new LinkedList<Persona>();
        listaLinked.add(new Persona(1,"luisina",30));
        listaLinked.add(new Persona(2,"Gabriel",30));
        listaLinked.add(new Persona(3,"Ibra",9));
        listaLinked.add(new Persona(4,"TodoCode",2));
        
        
        listaArray.remove(1);
        
        String nombreBorrar = "Gabriel";
        for(Persona persona2:listaLinked){
            if (persona2.getNombre().equals(nombreBorrar)) {
                listaLinked.remove(persona2);
                break;
            }
        }
        
        //recorre por indice
        
        /*System.out.println("-----------FOR-------------");
        
        for (int i = 0; i < lista.size(); i++) {
            System.out.println("Prueba: " + lista.get(i).getNombre());
        }*/
        
        System.out.println("----------A------------");
        //foreach
        //por cada persona, que esta dentro de la lista...
        //Tamaño lista
        System.out.println("---------Qué tamaño tienen las listas?---------");
        System.out.println("ArrayList: " + listaArray.size());
        System.out.println("LinkedList: " + listaLinked.size());

        //obtener primer objeto
        System.out.println("------PRIMER y último OBJETO (solo para LINKED LIST)------");
        System.out.println("Primero de LinkedList: " + listaLinked.getFirst().toString());
        System.out.println("Último de LinkedList: " + listaLinked.getLast().toString());

        //borrar toda la lista
        System.out.println("-----Borrando Listas...............");
        listaArray.clear();
        listaLinked.clear();

        //comprobar si está vacía
        System.out.println("---------Está vacía alguna lista?---------");
        System.out.println("ArrayList: " + listaArray.isEmpty());
        System.out.println("LinkedList: " + listaLinked.isEmpty());
    }
}
 