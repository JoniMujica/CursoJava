
package ejerciciopokemon;

public class Bulbasaur extends Pokemon implements IPlanta {

    public Bulbasaur() {
    }
    
    

    @Override
    protected void atacarPlacaje() {
        System.out.println("Hola soy bulbasaur y este es mi ataque placaje");
    }

    @Override
    protected void atacarAraniazo() {
        System.out.println("Hola soy bulbasaur y este es mi ataque araniazo");
    }

    @Override
    protected void atacarMordisco() {
        System.out.println("Hola soy bulbasaur y este es mi ataque Mordisco");
    }

    @Override
    public void atacarParalizar() {
        System.out.println("Hola soy Bulbasaur y este es mi ataque Paralizar");
    }

    @Override
    public void atacarDrenaje() {
        System.out.println("Hola soy Bulbasaur y este es mi ataque drenaje");
    }

    @Override
    public void atacarHojaAfilada() {
        System.out.println("Hola soy Bulbasaur y este es mi ataque HojaAfilada");
    }

    @Override
    public void atacarLatigoCepa() {
       System.out.println("Hola soy Bulbasaur y este es mi ataque LatigoCepa");
    }
    
}
