package com.tondeuse.service.impl;

import com.tondeuse.model.PositionOnPelouse;
import com.tondeuse.model.Tondeuse;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;

public class TondeuseServiceImplTest {

    @Test
    public void instructionsApplicationTrue(){
        PositionOnPelouse coinSupDroit = new PositionOnPelouse(3,3);

        Tondeuse tond = new Tondeuse(new PositionOnPelouse(2,2),"W");
        ArrayList<Tondeuse> tondeuseList = new ArrayList<>();
        tondeuseList.add(tond);

        ArrayList<String> instructionList = new ArrayList<>();
        instructionList.add("AGA");

        TondeuseServiceImpl service = new TondeuseServiceImpl(coinSupDroit, tondeuseList, instructionList);

        Assertions.assertEquals("1 1 S", service.instructionsApplication());
    }

    @Test
    public void instructionsApplicationTestBord(){
        PositionOnPelouse coinSupDroit = new PositionOnPelouse(2,2);

        Tondeuse tond = new Tondeuse(new PositionOnPelouse(0,0),"W");
        ArrayList<Tondeuse> tondeuseList = new ArrayList<>();
        tondeuseList.add(tond);

        ArrayList<String> instructionList = new ArrayList<>();
        instructionList.add("AAAGAAAGAAAGAAAG");

        TondeuseServiceImpl service = new TondeuseServiceImpl(coinSupDroit, tondeuseList, instructionList);

        Assertions.assertEquals("2 2 W", service.instructionsApplication());
    }
}
