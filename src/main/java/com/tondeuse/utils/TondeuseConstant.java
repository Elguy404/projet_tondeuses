package com.tondeuse.utils;

import com.tondeuse.model.InfoDirection;
import com.tondeuse.model.PositionOnPelouse;

import java.util.HashMap;
import java.util.Map;

/**
 * Classe contenant les constantes de l'application
 */
public final class TondeuseConstant {
    // INFO_DIRECTION_MAP est une map constante contenant les particularités de chaque direction (la direction est la clé de la map)
    public static final Map<String, InfoDirection> INFO_DIRECTION_MAP = new HashMap<>();
    static {
        INFO_DIRECTION_MAP.put("N",new InfoDirection("W","E",new PositionOnPelouse(0,1)));
        INFO_DIRECTION_MAP.put("S",new InfoDirection("E","W",new PositionOnPelouse(0,-1)));
        INFO_DIRECTION_MAP.put("W",new InfoDirection("S","N",new PositionOnPelouse(-1,0)));
        INFO_DIRECTION_MAP.put("E",new InfoDirection("N","S",new PositionOnPelouse(1,0)));
    }
}
