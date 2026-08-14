package model;

import spell.Expelliarmus;

/**
 * Representa al personaje de Ron Weasley.
 * Es una subclase concreta de {@link Character} que inicia con el hechizo Expelliarmus.
 * 
 * @author Sergio
 */
public class RonWeasley extends Character {

    /**
     * Crea una instancia de Ron Weasley con su configuración y hechizo por defecto.
     */
    public RonWeasley() {
        super("Ron Weasley", new Expelliarmus());
    }
}