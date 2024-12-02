package util;

import logic.GameFieldModel;

import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;

public class GameKeyListener extends KeyAdapter {

    private final GameFieldModel gameFieldModel;
    private boolean softDropPressed = false;

    public GameKeyListener(GameFieldModel gameFieldModel) {
        this.gameFieldModel = gameFieldModel;
    }

    @Override
    public void keyPressed(KeyEvent e) {
        if (gameFieldModel == null || !gameFieldModel.isRunning()) {
            return;
        }

        switch (e.getKeyCode()) {
            case KeyEvent.VK_LEFT:
                gameFieldModel.moveTetronimoOnXAxis(-1);
                break;
            case KeyEvent.VK_RIGHT:
                gameFieldModel.moveTetronimoOnXAxis(1);
                System.out.println("AAA");
                break;
            case KeyEvent.VK_SPACE:
                gameFieldModel.rotateTetronimo();
                break;
            case KeyEvent.VK_DOWN:
                if (!softDropPressed) {
                    gameFieldModel.softDrop(true);
                    softDropPressed = true;
                }
                break;
        }
    }

    @Override
    public void keyReleased(KeyEvent e) {
        if (e.getKeyCode() == KeyEvent.VK_DOWN && softDropPressed) {
            gameFieldModel.softDrop(false);
            softDropPressed = false;
        }
    }
}
