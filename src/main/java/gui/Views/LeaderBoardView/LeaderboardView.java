package gui.Views.LeaderBoardView;

import gui.Views.LeaderBoardView.Components.GradientLabel;
import util.Constants;
import util.Controller;

import javax.imageio.ImageIO;
import javax.swing.*;
import java.awt.*;
import java.io.IOException;
import java.net.URL;

public class LeaderboardView extends JPanel {

    private Controller controller;
    private Image backgroundImage;

    private final static int AMOUNT_SCORES = 8;
    private final GradientLabel[] labels = new GradientLabel[AMOUNT_SCORES];

    public LeaderboardView(Controller controller) {
        this.controller = controller;

        setLayout(null);
        setBackground(Color.BLUE);
        loadBackgroundImage();

        createHeader();
        createBorders();
        createScoreLabels();
    }

    private void createHeader() {
        JLabel header = new JLabel("Leaderboard", SwingConstants.CENTER);
        header.setForeground(Color.WHITE);
        header.setBounds(460, 25, 1000, 150);
        header.setFont(Constants.menuFont.deriveFont(Font.PLAIN, 70));
        add(header);
    }

    private void createBorders() {
        JPanel upper = new JPanel();
        upper.setBounds(0, 198, 1920, 2);
        upper.setBackground(Color.WHITE);
        add(upper);

        JPanel lower = new JPanel();
        lower.setBounds(0, Constants.FRAME_HEIGHT - 282, 1920, 2);
        lower.setBackground(Color.WHITE);
        add(lower);

        JPanel middle = new JPanel();
        middle.setBounds(959, 200, 2, Constants.FRAME_HEIGHT - 282 - 200);
        middle.setBackground(Color.WHITE);
        add(middle);
    }

    private void createScoreLabels() {
        for (int i = 0; i < labels.length; i++) {
            switch (i) {
                case 0 -> labels[i] = new GradientLabel((i + 1) + ". Bananas:   228192", Constants.GOLD, Color.WHITE);
                case 1 -> labels[i] = new GradientLabel((i + 1) + ". Bananas:   228192", Constants.SILVER, Color.WHITE);
                case 2 -> labels[i] = new GradientLabel((i + 1) + ". Bananas:   228192", Constants.BRONZE, Color.WHITE);
                default -> labels[i] = new GradientLabel((i + 1) + ". Bananas:   228192", Color.WHITE, Color.WHITE);
            }
            labels[i].setFont(Constants.menuFont.deriveFont(Font.PLAIN, 40));

            int[] position = calculateLabelPosition(i);
            labels[i].setBounds(position[0], position[1], 840, 130);
            add(labels[i]);
        }
    }

    private Color createGradientColor(Color startColor, Color endColor) {
        int redDiff = endColor.getRed() - startColor.getRed();
        int greenDiff = endColor.getGreen() - startColor.getGreen();
        int blueDiff = endColor.getBlue() - startColor.getBlue();

        return new Color(
                startColor.getRed() + redDiff / 2,
                startColor.getGreen() + greenDiff / 2,
                startColor.getBlue() + blueDiff / 2
        );
    }

    private int[] calculateLabelPosition(int index) {
        int x = 60, y = 222;
        for (int i = 0; i < AMOUNT_SCORES; i++) {
            if (i == index) {
                return new int[]{x, y};
            }

            if (i == 3) {
                x = 1020;
                y = 222;
            }
            else {
                y += 140;
            }
        }
        throw new IllegalArgumentException("Cannot calculate Label position for index: " + index);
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

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        // Draw the background image
        if (backgroundImage != null) {
            g.drawImage(backgroundImage, 0, 0, getWidth(), getHeight(), this);
        }
    }
}
