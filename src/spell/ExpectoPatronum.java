package spell;

/**
 * Estrategia concreta que implementa el hechizo Expecto Patronum.
 * 
 * @author Sergio
 */
public class ExpectoPatronum implements SpellStrategy {

    /**
     * Imprime en consola la ejecución del hechizo Expecto Patronum.
     */
    @Override
    public void performSpellStrategy() {
        System.out.println("Expecto Patronum!\n*summoned patronus*\n");
    }
}