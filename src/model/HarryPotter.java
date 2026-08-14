package model;

import spell.ExpectoPatronum;

/**
 * Representa al personaje de Harry Potter.
 * Es una subclase concreta de {@link Character} que inicia con el hechizo Expecto Patronum.
 * 
 * @author Sergio
 */
public class HarryPotter extends Character {

    /**
     * Crea una instancia de Harry Potter con su configuración y hechizo por defecto.
     */
    public HarryPotter() {
        super("Harry Potter", new ExpectoPatronum());
    }
}