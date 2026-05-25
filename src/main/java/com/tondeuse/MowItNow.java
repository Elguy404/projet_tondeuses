package com.tondeuse;

import com.tondeuse.model.PositionOnPelouse;
import com.tondeuse.model.Tondeuse;
import com.tondeuse.service.TondeuseService;
import com.tondeuse.service.impl.TondeuseServiceImpl;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * Main class for Java Repository Template.
 */
public class MowItNow {

    public static void main(String[] args) {

        PositionOnPelouse coin_sup_droit = null;
        ArrayList<Tondeuse> tondeusesList = new ArrayList<>();
        ArrayList<String> instructionList = new ArrayList<>();

        // liste des directions autorisées
        ArrayList<String> directionList = new ArrayList<>();
        directionList.add("N");
        directionList.add("S");
        directionList.add("W");
        directionList.add("E");

        // pattern pour vérifier que les séquences d'instruction ne contiennent que des caractéres autorisés
        Pattern instructionPattern = Pattern.compile("^(A*G*D*)*$");

        // Lecture du fichier
        try {
            int i = 1;
            List<String> lines = Files.readAllLines(Paths.get("input/exemple_square5_tond2"));
            // la première ligne contient la position du coin supérieur droit
            // Chaque tondeuse a besoin de deux lignes :
            // -la première contient la position et la direction
            // -la deuxième contient la séquence d'instruction
            if( lines.size()>1 && ( (lines.size() -1) % 2) == 0 ) {
                for (String line : lines) {
                    // traitement première ligne fichier
                    if (i == 1) {
                        String[] stringSplit = line.split(" ");
                        coin_sup_droit = new PositionOnPelouse(Integer.parseInt(stringSplit[0]), Integer.parseInt(stringSplit[1]));
                    } else if ( ( (i-1) % 2) == 1 ) {
                        // traitement première ligne d'un couple de ligne d'une tondeuse
                        String[] stringSplit = line.split(" ");
                        Tondeuse newTondeuse = new Tondeuse(
                                new PositionOnPelouse(Integer.parseInt(stringSplit[0]),
                                        Integer.parseInt(stringSplit[1])), stringSplit[2].toUpperCase());
                        // on vérifie que la direction est bien l'une des quatres autorisées
                        if(!(directionList.contains(newTondeuse.getDirection()))){
                            throw new RuntimeException("Mauvaise direction dans le fichier");
                        } else {
                            tondeusesList.add(newTondeuse);
                        }
                    } else {
                        // traitement deuxième ligne d'un couple de ligne d'une tondeuse
                        // on vérifie que le String d'instruction contient uniquement des lettres autorisées
                        Matcher instructionMatcher = instructionPattern.matcher(line.toUpperCase());
                        if(!(instructionMatcher.matches())) {
                            throw new RuntimeException("Mauvaise instruction dans le fichier");
                        } else {
                            instructionList.add(line.toUpperCase());
                        }
                    }
                    i++;
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }

        TondeuseService tondeuseService = new TondeuseServiceImpl(coin_sup_droit,tondeusesList,instructionList);
        String result = tondeuseService.instructionsApplication();

        System.out.printf("%s%n",result);
    }
}
