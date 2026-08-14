package spell;

/**
 * Estrategia concreta que implementa el hechizo Expelliarmus.
 * 
 * @author Sergio
 */
public class Expelliarmus implements SpellStrategy {

    /**
     * Imprime en consola la ejecución del hechizo Expelliarmus.
     */
    @Override
    public void performSpellStrategy() {
        System.out.println("Expelliarmus!\n*rival has been unarmed*\n");
    }
}