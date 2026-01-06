
package ec.edu.espoch.claseabstracta;


public class Leones extends Felinos {
    
    @Override
    public String getSonido() {
        return "rugido";
    }
    
    @Override
    public String getNombreCientifico(){
        return "Pantera leo";
    }
    
    @Override
    public String getAlimentos (){
        return "carnivora";
    }
    
    @Override
    public String getHabitat (){
        return "pradera";
    }
}
