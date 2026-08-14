package spell;

/**
 * Interfaz que define el contrato para los hechizos del videojuego.
 * Representa la Estrategia dentro del patrón de diseño Strategy.
 * 
 * @author Sergio
 */
public interface SpellStrategy {
    
    /**
     * Ejecuta el comportamiento específico de la estrategia del hechizo.
     */
    public void performSpellStrategy();
}