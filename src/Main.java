import model.Character;
import model.HermioneGranger;
import spell.OculusReparo;

/**
 * Clase principal que prueba la ejecución y el cambio dinámico de estrategias
 * de hechizos utilizando el patrón Strategy.
 * 
 * @author Sergio
 */
public class Main {
    
    /**
     * Punto de entrada principal de la aplicación.
     * 
     * @param args Argumentos de la línea de comandos.
     */
    public static void main(String[] args) {
        
        Character hermione = new HermioneGranger();
        hermione.performSpell();
        
        // Cambio de comportamiento en tiempo de ejecución
        hermione.setSpell(new OculusReparo());
        hermione.performSpell();
    }
}