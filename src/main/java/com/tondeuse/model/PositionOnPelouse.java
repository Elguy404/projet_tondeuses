package com.tondeuse.model;

/**
 * La classe PositionOnPelouse a pour but de définir des coordonnées sous la forme de deux variables entières.
 */
public class PositionOnPelouse {
    private int abs;
    private int ord;

    public PositionOnPelouse(int abs, int ord) {
        this.abs = abs;
        this.ord = ord;
    }

    public int getAbs() {
        return abs;
    }

    public void setAbs(int abs) {
        this.abs = abs;
    }

    public int getOrd() {
        return ord;
    }

    public void setOrd(int ord) {
        this.ord = ord;
    }

    /**
     * Cette méthode permet d'additionner les coordonnées de l'objet à celles du paramétre en entrée.
     * @param position objet contenant les coordonnées à ajouter
     * @return le résultat de l'addition
     */
    public PositionOnPelouse addPosition(PositionOnPelouse position){
        return new PositionOnPelouse(this.abs + position.getAbs(), this.ord + position.getOrd());
    }
}
