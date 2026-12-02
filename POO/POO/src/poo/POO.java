/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package poo;

/**
 *
 * @author Jonathan
 */
public class POO {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Alumno alu1 = new Alumno();
        Alumno alu2 = new Alumno(5,"Luisina","de paula");
        
        System.out.println("la id del alumno 2 es: " + alu2.getId());
        System.out.println("el nombre del alumno 2 es: " + alu2.getNombre());
        System.out.println("el apellido del alumno 2 es: " + alu2.getApellido());
        
        alu1.setId(8);
        alu1.setNombre("Suscribite");
        alu1.setApellido("TodoCode");
        
        System.out.println("-----------------");
        
        System.out.println("la id del alumno 1 es: " + alu1.getId());
        System.out.println("el nombre del alumno 1 es: " + alu1.getNombre());
        System.out.println("el apellido del alumno 1 es: " + alu1.getApellido());
        
        System.out.println("-----------------");
        alu2.setId(35);
        System.out.println("la id del alumno 2 es: " + alu2.getId());
        System.out.println("el nombre del alumno 2 es: " + alu2.getNombre());
        System.out.println("el apellido del alumno 2 es: " + alu2.getApellido());
    }
    
}
