package util;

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

    public void startSinglePlayerGame() {
        singlePlayerView = new SinglePlayerView();
        mainPanel.add(singlePlayerView, "SinglePlayerView");

        frame.setSize(new Dimension(Constants.SINGLE_PLAYER_VIEW_WIDTH, Constants.SINGLE_PLAYER_VIEW_HEIGHT));
        frame.repaint();

        gameFieldModel = new GameFieldModel(this);
        addKeyListener();

        cardLayout.show(mainPanel, "SinglePlayerView");
    }

    public void addKeyListener() {
        frame.addKeyListener(new KeyAdapter() {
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
                }
            }
        });
    }

    public void updateGameField(Field[][] gameField) {
        singlePlayerView.updateGameField(gameField);
    }

    public void updateSinglePlayerView(int lines) {
        singlePlayerView.updateLinesPanel(lines);
    }
}
