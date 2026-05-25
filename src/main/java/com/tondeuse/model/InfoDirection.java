package com.tondeuse.model;

/**
 * Classe contenant les particularités d'une direction
 */
public class InfoDirection {
    // Direction suivante dans le sens anti-horaire
    private String direction_anti_horaire;
    // Direction suivante dans le sens horaire
    private String direction_horaire;
    // Différentiel de position en cas de mouvement
    private PositionOnPelouse differentiel_mouvement;

    public InfoDirection(String direction_anti_horaire, String direction_horaire, PositionOnPelouse differentiel_mouvement) {
        this.direction_anti_horaire = direction_anti_horaire;
        this.direction_horaire = direction_horaire;
        this.differentiel_mouvement = differentiel_mouvement;
    }

    public String getDirection_anti_horaire() {
        return direction_anti_horaire;
    }

    public void setDirection_anti_horaire(String direction_anti_horaire) {
        this.direction_anti_horaire = direction_anti_horaire;
    }

    public String getDirection_horaire() {
        return direction_horaire;
    }

    public void setDirection_horaire(String direction_horaire) {
        this.direction_horaire = direction_horaire;
    }

    public PositionOnPelouse getDifferentiel_mouvement() {
        return differentiel_mouvement;
    }

    public void setDifferentiel_mouvement(PositionOnPelouse differentiel_mouvement) {
        this.differentiel_mouvement = differentiel_mouvement;
    }
}
