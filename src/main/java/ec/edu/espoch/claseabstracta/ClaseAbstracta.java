
package ec.edu.espoch.claseabstracta;


public class ClaseAbstracta {

    public static void main(String[] args) {
        
        
        Animal[] animales = new Animal [4];
        
        animales[0]= new Perros();
        animales[1]= new Lobos();
        animales[2]= new Leones();
        animales[3]= new Gatos();
        
        for (int i = 0; i < animales.length; i++){
            System.out.println(animales[i].getNombreCientifico());
            System.out.println("Sonido:"+animales[i].getSonido());
            System.out.println("Alimentos:"+animales[i].getAlimentos());
            System.out.println("Haabitat:"+animales[i].getHabitat());
        }
    }
}
