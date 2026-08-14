package spell;

/**
 * Estrategia concreta que implementa el hechizo Wingardium Leviosa.
 * 
 * @author Sergio
 */
public class WingardiumLeviosa implements SpellStrategy {

    /**
     * Imprime en consola la ejecución del hechizo Wingardium Leviosa.
     */
    @Override
    public void performSpellStrategy() {
        System.out.println("Wingardium Leviosa!\n*object levitates*\n");
    }
}