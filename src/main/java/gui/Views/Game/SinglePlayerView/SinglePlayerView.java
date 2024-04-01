package gui.Views.Game.SinglePlayerView;


import enums.GameMode;
import enums.TetronimoType;
import gui.Views.Game.Components.Panels.*;
import gui.Dialogs.GameOverDialog;
import logic.Field;
import util.Constants;
import util.Controller;

import javax.imageio.ImageIO;
import javax.swing.*;
import java.awt.*;
import java.io.IOException;
import java.net.URL;


public class SinglePlayerView extends JPanel {

    private Controller controller;

    private GamePanel gamePanel;
    private GameModePanel gameModePanel;
    private LevelPanel levelPanel;
    private LinesPanel linesPanel;
    private NextPanel nextPanel;
    private ScorePanel scorePanel;
    private StatisticsPanel statisticsPanel;

    private Image backgroundImage;

    public SinglePlayerView(GameMode gameMode, Controller controller) {
        this.controller = controller;
        setLayout(null);

        buildUI(gameMode);
    }

    private void buildUI(GameMode gameMode) {
        loadBackgroundImage();

        createGamePanel();
        createLinesPanel();
        createGameModePanel(gameMode);
        createStatisticsPanel();
        createScorePanel();
        createNextPanel();
        createLevelPanel();
    }

    private void loadBackgroundImage() {
        try {
            URL imageURL = getClass().getResource("/Tetris_SinglePlayer_Background.jpg");
            if (imageURL != null) {
                backgroundImage = ImageIO.read(imageURL);
            }
        } catch (IOException e) {
            System.err.println("Loading the background image failed!");
            e.printStackTrace();
        }
    }

    // TODO: Put into GamePanel class
    public void updateGameField(Field[][] gameField) {
        for (int i = 0; i < gameField.length; i++) {
            for (int j = 0; j < gameField[0].length; j++) {
                gamePanel.getGameField()[i][j].setBackground(gameField[i][j].getColor());
            }
        }
        gamePanel.repaint();
    }

    private void createGamePanel() {
        gamePanel = new GamePanel();
        gamePanel.setBounds(450, 120, 300, 720);
        add(gamePanel);
    }

    private void createLinesPanel() {
        linesPanel = new LinesPanel();
        linesPanel.setBounds(410, 20, 380, 80);
        add(linesPanel);
    }

    private void createGameModePanel(GameMode gameMode) {
        gameModePanel = new GameModePanel();
        gameModePanel.setBounds(55, 60, 300, 100);
        gameModePanel.updateLabel(gameMode);
        add(gameModePanel);
    }

    private void createStatisticsPanel() {
        statisticsPanel = new StatisticsPanel();
        statisticsPanel.setBounds(25, 200, 360, 640);
        add(statisticsPanel);
    }

    private void createScorePanel() {
        scorePanel = new ScorePanel();
        scorePanel.setBounds(780, 150, 220, 250);
        add(scorePanel);
    }

    private void createNextPanel() {
        nextPanel = new NextPanel();
        nextPanel.setBounds(780, 440, 150, 210);
        add(nextPanel);
    }

    private void createLevelPanel() {
        levelPanel = new LevelPanel();
        levelPanel.setBounds(780, 720, 280, 100);
        add(levelPanel);
    }

    public void updateView(int lines, int level, int score) {
        linesPanel.updateLabel(lines);
        levelPanel.updateLabel(level);
        scorePanel.updateLabel(score);
    }

    public void updateNextTetronimo(TetronimoType tetronimoType) {
        nextPanel.displayTetronimo(tetronimoType);
    }

    public void updateStatistics(TetronimoType tetronimoType) {
        statisticsPanel.increaseCounter(tetronimoType);
    }

    public void showGameOver() {
        GameOverDialog dialog = new GameOverDialog(this);
        dialog.setVisible(true);
    }

    public void endGame() {
        controller.showCard(Constants.HIGHSCORE_VIEW_CARD);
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
