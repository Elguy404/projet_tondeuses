package com.tondeuse.service;

/**
 * Service gérant les actions des tondeuses
 */
public interface TondeuseService {

    /**
     * Méthode pour appliquer à chaque tondeuse sa séquence d'instruction
     * @return un string contenant la position et direction des tondeuses à la fin
     */
    public String instructionsApplication();
}
