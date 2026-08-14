package spell;

/**
 * Estrategia concreta que implementa el hechizo Oculus Reparo.
 * 
 * @author Sergio
 */
public class OculusReparo implements SpellStrategy {

    /**
     * Imprime en consola la ejecución del hechizo Oculus Reparo.
     */
    @Override
    public void performSpellStrategy() {
        System.out.println("Oculus Reparo!\n*glasses were repaired*\n");
    }
}