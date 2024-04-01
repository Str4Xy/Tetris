package gui.Views.Game.Components.Panels;

import util.Constants;

import javax.swing.*;
import java.awt.*;

public class GamePanel extends JPanel {

    private JPanel[][] gameField;

    public GamePanel() {
        setLayout(new GridLayout(Constants.TETRIS_HEIGHT, Constants.TETRIS_WIDTH));

        createGameField();
    }

    private void createGameField() {
        gameField = new JPanel[Constants.TETRIS_HEIGHT][Constants.TETRIS_WIDTH];

        for (int i = 0; i < Constants.TETRIS_HEIGHT; i++) {
            for (int j = 0; j < Constants.TETRIS_WIDTH; j++) {
                gameField[i][j] = new JPanel();
                gameField[i][j].setBorder(BorderFactory.createLoweredSoftBevelBorder());
                gameField[i][j].setBackground(Color.LIGHT_GRAY);

                add(gameField[i][j]);
            }
        }
    }

    public JPanel[][] getGameField() {
        return gameField;
    }
}
