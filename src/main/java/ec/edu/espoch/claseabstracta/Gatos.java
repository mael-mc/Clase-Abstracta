
package ec.edu.espoch.claseabstracta;

public class Gatos extends Felinos {
    
    @Override
    public String getSonido() {
        return "maullido";
    }
    
    @Override
    public String getNombreCientifico(){
        return "esFelis silvestris catus";
    }
    
    @Override
    public String getAlimentos (){
        return "ratones";
    }
    
    @Override
    public String getHabitat (){
        return "domestico";
    }
}
