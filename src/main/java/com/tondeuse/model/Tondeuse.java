package com.tondeuse.model;

public class Tondeuse {
    private PositionOnPelouse position;
    private String direction;

    public Tondeuse(PositionOnPelouse position, String direction) {
        this.position = position;
        this.direction = direction;
    }

    public PositionOnPelouse getPosition() {
        return position;
    }

    public void setPosition(PositionOnPelouse position) {
        this.position = position;
    }

    public String getDirection() {
        return direction;
    }

    public void setDirection(String direction) {
        this.direction = direction;
    }
}
