package util;

import gui.Frame;
import gui.MenuView.MenuView;

import javax.swing.*;
import java.awt.*;

public class Controller {

    private Frame frame;
    private final JPanel mainPanel;
    private final CardLayout cardLayout;

    private MenuView menuView;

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
        menuView = new MenuView();
        mainPanel.add(menuView, "MenuView");
    }
}
