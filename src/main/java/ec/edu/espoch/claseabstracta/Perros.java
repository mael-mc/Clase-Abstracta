
package ec.edu.espoch.claseabstracta;

public class Perros extends Caninos {
    
    @Override
    public String getSonido() {
        return "ladrido";
    }
    
    @Override
    public String getNombreCientifico(){
        return "Canislupis Familiaris";
    }
    
    @Override
    public String getAlimentos (){
        return "carnivora";
    }
    
    @Override
    public String getHabitat (){
        return "domestico";
    }
}
