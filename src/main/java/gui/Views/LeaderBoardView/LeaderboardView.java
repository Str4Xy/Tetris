package gui.Views.LeaderBoardView;

import enums.GameMode;
import gui.Views.LeaderBoardView.Components.GradientLabel;
import gui.Views.LeaderBoardView.Components.NamePanel;
import util.AlphaContainer;
import util.Constants;
import util.Controller;
import util.FileHandler;

import javax.imageio.ImageIO;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.IOException;
import java.net.URL;

public class LeaderboardView extends JPanel {

    private Controller controller;
    private Image backgroundImage;

    private final static int AMOUNT_SCORES = 8;
    private final GradientLabel[] labels = new GradientLabel[AMOUNT_SCORES];

    private JLabel personalScore;
    private NamePanel namePanel;
    private JButton save, exit;


    public LeaderboardView(Controller controller) {
        this.controller = controller;

        setLayout(null);
        setBackground(Color.BLUE);
        loadBackgroundImage();

        createHeader();
        createBorders();
        createScoreLabels();
        createPersonalScoreLabel();
        createNamePanel();
        createSaveButton();
        createExitButton();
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

            int[] position = calculateLabelPosition(i);
            labels[i].setBounds(position[0], position[1], 840, 130);
            labels[i].setFont(Constants.menuFont.deriveFont(Font.PLAIN, 40));
            add(labels[i]);
        }
    }

    private void createPersonalScoreLabel() {
        personalScore = new JLabel("Score: XXXXXX", SwingConstants.CENTER);
        personalScore.setFont(Constants.menuFont.deriveFont(Font.PLAIN, 40));
        personalScore.setForeground(Color.WHITE);
        personalScore.setBackground(Constants.TRANSLUCENT_BLACK);

        add(AlphaContainer.wrap(personalScore, 60, 865, 600, 100));
        personalScore.setVisible(false);
        personalScore.getParent().setVisible(false);
    }

    private void createNamePanel() {
        namePanel = new NamePanel();
        add(AlphaContainer.wrap(namePanel, 780, 865, 600, 100));

        namePanel.setVisible(false);
        namePanel.getParent().setVisible(false);
    }

    private void createSaveButton() {
        save = new JButton("Save");
        save.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                System.out.println("Save Button pressed");
                namePanel.setVisible(false);
                namePanel.getParent().setVisible(false);
                save.setVisible(false);
                save.getParent().setVisible(false);
                exit.setVisible(true);
                exit.getParent().setVisible(true);

                saveHighScore();
            }
        });
        createButton(save);

        save.setVisible(false);
        save.getParent().setVisible(false);
    }

    private void createExitButton() {
        exit = new JButton("Exit");
        exit.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                personalScore.setVisible(false);
                personalScore.getParent().setVisible(false);
                controller.resetMenuView();
                controller.showCard(Constants.MENU_VIEW_CARD);
            }
        });
        createButton(exit);
    }

    private void createButton(JButton button) {
        button.setFont(Constants.menuFont.deriveFont(Font.PLAIN, 40));
        button.setForeground(Color.WHITE);
        button.setBackground(Constants.TRANSLUCENT_BLACK);
        button.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {

            }
        });

        add(AlphaContainer.wrap(button, 1500, 865, 300, 100));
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

    public void prepare(int score) {
        // TODO: Put GameMode in Parameters
        Highscore[] highScores = FileHandler.readScoresFromFile(GameMode.A_TYPE);
        updateHighScoreLabels(highScores);

        if (isAHighscore(score, highScores)) {
            save.setVisible(true);
            save.getParent().setVisible(true);
            namePanel.setVisible(true);
            namePanel.getParent().setVisible(true);
            personalScore.setVisible(true);
            personalScore.getParent().setVisible(true);
            exit.setVisible(false);
            exit.getParent().setVisible(false);
        }
        else {
            exit.setVisible(true);
            exit.getParent().setVisible(true);
        }

        personalScore.setVisible(true);
        personalScore.getParent().setVisible(true);
        personalScore.setText(String.format("Score: %06d", score));
    }

    private void updateHighScoreLabels(Highscore[] highScores) {
        for (int i = 0; i < labels.length; i++) {
            labels[i].setText(buildHighscoreText(highScores[i], labels[i].getText().charAt(0)));
        }
    }

    private String buildHighscoreText(Highscore highScore, char number) {
        int amountSpaces = 16 - highScore.getName().length() - 7;
        return String.format(number + ". " + highScore.getName() +":%s%06d", " ".repeat(amountSpaces), highScore.getScore());
    }

    private boolean isAHighscore(int score, Highscore[] highScores) {
        for (Highscore highscore : highScores) {
            if (score > highscore.getScore()) {
                return true;
            }
        }
        return false;
    }

    private void saveHighScore() {
        int score = Integer.parseInt(personalScore.getText().split(": ")[1]);

        Highscore[] highScores = getUpdatedHighScores(new Highscore(namePanel.getNameInTextField(), score));
        updateHighScoreLabels(highScores);
        FileHandler.writeScoresToFile(highScores);
    }

    private Highscore[] getUpdatedHighScores(Highscore score) {
        // TODO: Make it work for all GameModes AND optimize this piece of code
        Highscore[] highScores =  FileHandler.readScoresFromFile(GameMode.A_TYPE);
        Highscore temp = null;

        for (int i = 0; i < highScores.length; i++) {
            if (temp == null && score.getScore() > highScores[i].getScore()) {
                temp = highScores[i];
                highScores[i] = score;
            }

            if (temp != null && i != highScores.length - 1) {
                Highscore temp2 = highScores[i + 1];
                highScores[i + 1] = temp;
                temp = temp2;
            }
        }
        return highScores;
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
