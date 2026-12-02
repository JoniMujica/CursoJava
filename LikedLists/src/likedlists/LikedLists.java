
package likedlists;

import java.util.LinkedList;
import java.util.List;

public class LikedLists {

    public static void main(String[] args) {
        List<Persona> lista = new LinkedList<Persona>();
        lista.add(new Persona(1,"luisina",30));
        lista.add(new Persona(2,"Gabriel",30));
        lista.add(new Persona(3,"Ibra",9));
        lista.add(new Persona(4,"TodoCode",2));
        
        //Agregar a principio
        lista.add(0,new Persona(5,"Probando",98));
        
        //recorre por indice
        
        System.out.println("------LUEGO DE ELIMINAR--------");
//recorrido por foreach
System.out.println("--------ARRAYLIST---------");
    for (Persona persona:listaArray) {
        System.out.println("prueba " + persona.getNombre());
    }

System.out.println("--------LINKEDLIST--------");
    for (Persona persona:listaLinked) {
        System.out.println("prueba " + persona.getNombre());
    }

//Tamaño lista
System.out.println("---------Qué tamaño tienen las listas?---------");
System.out.println("ArrayList: " + listaArray.size());
System.out.println("LinkedList: " + listaLinked.size());

//obtener primer objeto
System.out.println("-------PRIMER y último OBJETO (solo para LINKED LIST)-------");
System.out.println("Primero de LinkedList: " + listaLinked.getFirst().toString());
System.out.println("Ultimo de LinkedList: " + listaLinked.getLast().toString());

    }
    
}
