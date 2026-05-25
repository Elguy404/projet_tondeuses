package com.tondeuse.service.impl;

import com.tondeuse.model.PositionOnPelouse;
import com.tondeuse.model.Tondeuse;
import com.tondeuse.service.TondeuseService;
import com.tondeuse.utils.TondeuseConstant;

import java.util.ArrayList;

public class TondeuseServiceImpl implements TondeuseService {
    // coordonnées du coin supérieur droit
    public PositionOnPelouse coin_sup_droit;
    // liste des tondeuses
    public ArrayList<Tondeuse> tondeuseList;
    // liste des séquence d'instruction de chaque tondeuse
    public ArrayList<String> instructionList;

    public PositionOnPelouse getCoin_sup_droit() {
        return coin_sup_droit;
    }

    public void setCoin_sup_droit(PositionOnPelouse coin_sup_droit) {
        this.coin_sup_droit = coin_sup_droit;
    }

    public ArrayList<Tondeuse> getTondeuseList() {
        return tondeuseList;
    }

    public void setTondeuseList(ArrayList<Tondeuse> tondeuseList) {
        this.tondeuseList = tondeuseList;
    }

    public ArrayList<String> getInstructionList() {
        return instructionList;
    }

    public void setInstructionList(ArrayList<String> instructionList) {
        this.instructionList = instructionList;
    }

    public TondeuseServiceImpl(PositionOnPelouse coin_sup_droit, ArrayList<Tondeuse> tondeuseList, ArrayList<String> instructionList) {
        this.coin_sup_droit = coin_sup_droit;
        this.tondeuseList = tondeuseList;
        this.instructionList = instructionList;
    }

    @Override
    public String instructionsApplication() {
        String result = "";

        // On parcourt les deux listes qui ont la même taille
        for (int i=0;i<this.tondeuseList.size();i++){
            Tondeuse currentTondeuse = this.tondeuseList.get(i);
            String currentInstruction = this.instructionList.get(i);
            // On parcourt les instructions de la tondeuse
            for(int j=0;j<currentInstruction.length();j++){
                // application de l'instruction
                switch(currentInstruction.charAt(j)) {
                    case 'D':
                        // On modifie la direction dans le sens horaire
                        currentTondeuse = new Tondeuse(currentTondeuse.getPosition(),
                                TondeuseConstant.INFO_DIRECTION_MAP.get(currentTondeuse.getDirection()).getDirection_horaire());
                        break;
                    case 'G':
                        // On modifie la direction dans le sens anti-horaire
                        currentTondeuse = new Tondeuse(currentTondeuse.getPosition(),
                                TondeuseConstant.INFO_DIRECTION_MAP.get(currentTondeuse.getDirection()).getDirection_anti_horaire());
                        break;
                    default:
                        // On avance d'un dans la direction de la tondeuse
                        PositionOnPelouse nextPosition = currentTondeuse.getPosition().addPosition(
                                TondeuseConstant.INFO_DIRECTION_MAP.get(currentTondeuse.getDirection()).getDifferentiel_mouvement());
                        // contrôle qu'on ne dépasse pas d'un des bord
                        if(nextPosition.getOrd() >= 0 && nextPosition.getAbs() >= 0 &&
                                nextPosition.getOrd() <= this.coin_sup_droit.getOrd() && nextPosition.getAbs() <= this.coin_sup_droit.getAbs()) {
                            currentTondeuse.setPosition(nextPosition);
                        }
                }
            }
            // concaténation des positions et de la direction des tondeuses
            result = result.concat( currentTondeuse.getPosition().getAbs()
                    + " " + currentTondeuse.getPosition().getOrd() + " " +currentTondeuse.getDirection() + " ");
        }
        return result.substring(0, result.length()-1);
    }
}
