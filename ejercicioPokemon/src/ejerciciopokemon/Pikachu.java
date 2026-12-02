
package ejerciciopokemon;

public class Pikachu extends Pokemon implements IElectrico{

    public Pikachu() {
    }
    

    @Override
    protected void atacarPlacaje() {
        System.out.println("Hola soy Pikachu y este es mi ataque placaje");
    }

    @Override
    protected void atacarAraniazo() {
        System.out.println("Hola soy Pikachu y este es mi ataque araniazo");
    }

    @Override
    protected void atacarMordisco() {
        System.out.println("Hola soy Pikachu y este es mi ataque mordisco");
    }

    @Override
    public void atacarlmpactrueno() {
        System.out.println("Hola soy Pikachu y este es mi ataque lmpactrueno");
    }

    @Override
    public void atacarpuni0Trueno() {
        System.out.println("Hola soy Pikachu y este es mi ataque punioTrueno");
    }

    @Override
    public void atacarRayo() {
        System.out.println("Hola soy Pikachu y este es mi ataque Rayo");
    }

    @Override
    public void atacarRayoCarga() {
        System.out.println("Hola soy Pikachu y este es mi ataque Rayo Carga");
    }
    
}
