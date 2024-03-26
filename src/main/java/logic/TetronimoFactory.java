package logic;

import enums.TetrominoType;
import gui.Components.Tetronimo;
import util.Constants;

import java.awt.*;

public class TetronimoFactory {

    private TetronimoFactory() {
        // No Instantiation
    }

    public static Tetronimo createRandomTetronimo() {
        return new Tetronimo(getRandomTetronimoType(),
                new Point(Constants.TETRONIMO_START_POS_X, Constants.TETRONIMO_START_POS_Y));
    }

    private static TetrominoType getRandomTetronimoType() {
        return TetrominoType.values()[(int) (Math.random() * TetrominoType.values().length)];
    }
}
