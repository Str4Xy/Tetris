package logic;

import enums.TetronimoType;
import gui.Components.Tetronimo;
import util.Constants;

import java.awt.*;

public class TetronimoFactory {

    private TetronimoFactory() {
        // No Instantiation
    }

    public static Tetronimo createRandomTetronimo() {
        return new Tetronimo(getRandomTetronimoType());
    }

    private static TetronimoType getRandomTetronimoType() {
        return TetronimoType.values()[(int) (Math.random() * TetronimoType.values().length)];
    }
}
