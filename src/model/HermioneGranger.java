package model;

import spell.WingardiumLeviosa;

/**
 * Representa al personaje de Hermione Granger.
 * Es una subclase concreta de {@link Character} que inicia con el hechizo Wingardium Leviosa.
 * 
 * @author Sergio
 */
public class HermioneGranger extends Character {

    /**
     * Crea una instancia de Hermione Granger con su configuración y hechizo por defecto.
     */
    public HermioneGranger() {
        super("Hermione Granger", new WingardiumLeviosa());
    }
}