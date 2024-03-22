package util;

import gui.Frame;
import gui.MenuView.MenuView;
import gui.SinglePlayerView.SinglePlayerView;

import javax.swing.*;
import java.awt.*;

public class Controller {

    private Frame frame;
    private final JPanel mainPanel;
    private final CardLayout cardLayout;

    private MenuView menuView;
    private SinglePlayerView singlePlayerView;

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

    public void createSinglePlayerView() {
        singlePlayerView = new SinglePlayerView();
        mainPanel.add(singlePlayerView, "SinglePlayerView");

        frame.setSize(new Dimension(Constants.SINGLE_PLAYER_VIEW_WIDTH, Constants.SINGLE_PLAYER_VIEW_HEIGHT));
        frame.repaint();


        cardLayout.show(mainPanel, "SinglePlayerView");
    }
}
