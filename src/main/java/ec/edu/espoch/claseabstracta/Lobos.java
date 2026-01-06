
package ec.edu.espoch.claseabstracta;

public class Lobos extends Caninos {
    
   @Override
    public String getSonido() {
        return "aullido";
    }
    
    @Override
    public String getNombreCientifico(){
        return "Canislupis";
    }
    
    @Override
    public String getAlimentos (){
        return "carnivora";
    }
    
    @Override
    public String getHabitat (){
        return "bosque";
    }
}
