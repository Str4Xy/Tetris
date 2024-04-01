package util;

import enums.GameMode;
import enums.TetronimoType;
import gui.Frame;
import gui.MenuView.MenuView;
import gui.SinglePlayerView.SinglePlayerView;
import logic.Field;
import logic.GameFieldModel;

import javax.swing.*;
import java.awt.*;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;

public class Controller {

    private Frame frame;
    private final JPanel mainPanel;
    private final CardLayout cardLayout;

    private MenuView menuView;
    private SinglePlayerView singlePlayerView;
    private GameFieldModel gameFieldModel;

    public Controller() {
        cardLayout = new CardLayout();
        mainPanel = new JPanel(cardLayout);
    }

    public void startGUI() {
        createMenuView();
        cardLayout.show(mainPanel, "MenuView");

        // Creates the JFrame and shows it
        frame = new Frame(mainPanel);
    }

    private void createMenuView() {
        menuView = new MenuView(this);
        mainPanel.add(menuView, "MenuView");
    }

    public void startSinglePlayerGame(GameMode gameMode) {
        singlePlayerView = new SinglePlayerView(gameMode);
        mainPanel.add(singlePlayerView, "SinglePlayerView");

        frame.setSize(new Dimension(Constants.SINGLE_PLAYER_VIEW_WIDTH, Constants.SINGLE_PLAYER_VIEW_HEIGHT));
        frame.repaint();

        gameFieldModel = new GameFieldModel(this);
        addKeyListener();

        cardLayout.show(mainPanel, "SinglePlayerView");
    }

    public void addKeyListener() {
        frame.addKeyListener(new KeyAdapter() {

            boolean softDropPressed = false;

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
        });
    }

    public void updateGameField(Field[][] gameField) {
        singlePlayerView.updateGameField(gameField);
    }

    public void updateSinglePlayerView(int lines, int level, int score) {
        singlePlayerView.updateView(lines, level, score);
    }

    public void updateNextTetronimo(TetronimoType activeType, TetronimoType nextType) {
        singlePlayerView.updateStatistics(activeType);
        singlePlayerView.updateNextTetronimo(nextType);
    }
}