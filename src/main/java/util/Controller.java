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
    private GameFieldModel logic;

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

        logic = new GameFieldModel(this);
        addKeyListener();

        cardLayout.show(mainPanel, "SinglePlayerView");
    }

    public void addKeyListener() {
        frame.addKeyListener(new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent e) {
                int keyCode = e.getKeyCode();
                System.out.println(keyCode);
                switch (keyCode) {
                    case KeyEvent.VK_LEFT:
                        logic.moveTetronimoOnXAxis(-1);
                        break;
                    case KeyEvent.VK_RIGHT:
                        logic.moveTetronimoOnXAxis(1);
                        break;
                    case KeyEvent.VK_SPACE:
                        logic.rotateTetronimo();
                        break;
                }
            }

        });
    }

    public void updateGameField(Field[][] gameField) {
        singlePlayerView.updateGameField(gameField);
    }
}
