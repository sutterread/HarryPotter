package model;

import spell.SpellStrategy;

/**
 * Representa la clase base para los personajes del videojuego.
 * Actúa como el Contexto dentro del patrón de diseño Strategy.
 * 
 * @author Sergio
 */
public class Character {
    
    /** Nombre del personaje */
    private String name;
    
    /** Referencia a la estrategia de hechizo actual */
    protected SpellStrategy spell;

    /**
     * Constructor para inicializar un personaje con su nombre y su hechizo inicial.
     * 
     * @param name Nombre del personaje.
     * @param spell Estrategia de hechizo inicial asignada.
     */
    public Character(String name, SpellStrategy spell) {
        this.name = name;
        this.spell = spell;
    }

    /**
     * Ejecuta el hechizo que el personaje tiene asignado en ese momento,
     * delegando la acción a la estrategia concreta.
     */
    public void performSpell() {
        spell.performSpellStrategy();
    }

    /**
     * Permite cambiar la estrategia de hechizo del personaje en tiempo de ejecución.
     * 
     * @param spell Nueva estrategia de hechizo a asignar.
     */
    public void setSpell(SpellStrategy spell) {
        this.spell = spell;
    }
}