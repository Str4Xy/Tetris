package gui.Views.MenuView;

import util.Constants;
import util.Controller;

import javax.imageio.ImageIO;
import javax.swing.*;
import java.awt.*;
import java.io.IOException;
import java.net.URL;

public class MenuView extends JPanel {

    private Image backgroundImage;

    // Components
    private ButtonBox buttonBox;

    public MenuView(Controller controller) {
        setLayout(null);
        buildView(controller);
    }

    private void buildView(Controller controller) {
        loadBackgroundImage();
        createMainMenuLabel();
        createButtonBox(controller);
    }

    private void createMainMenuLabel() {
        JLabel mainMenuLabel = new JLabel("Main Menu:", SwingConstants.CENTER);
        int mainMenuLabelFontSize = 70;

        // Sets font settings and adds the Label to the View
        mainMenuLabel.setFont(Constants.menuFont.deriveFont(Font.PLAIN, mainMenuLabelFontSize));
        mainMenuLabel.setForeground(Color.WHITE);
        mainMenuLabel.setBounds(50, 50, 800, 150);
        add(mainMenuLabel);
    }

    private void createButtonBox(Controller controller) {
        buttonBox = new ButtonBox(controller);
        buttonBox.setBounds(50, 200, 800, 600);
        add(buttonBox);
    }

    private void loadBackgroundImage() {
        try {
            URL imageURL = getClass().getResource("/Tetris_menu_background.jpg");
            if (imageURL != null) {
                backgroundImage = ImageIO.read(imageURL);
            }
        } catch (IOException e) {
            System.err.println("Loading the background image failed!");
            e.printStackTrace();
        }
    }

    public void resetMenu() {
        buttonBox.resetMenu();
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        // Draw the background image
        if (backgroundImage != null) {
            g.drawImage(backgroundImage, 0, 0, getWidth(), getHeight(), this);
        }
    }
}
