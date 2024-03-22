package gui.SinglePlayerView;


import gui.Components.*;

import javax.swing.*;
import java.awt.*;

public class SinglePlayerView extends JPanel {

    private GamePanel gamePanel;
    private GameModePanel gameModePanel;
    private LevelPanel levelPanel;
    private LinesPanel linesPanel;
    private NextPanel nextPanel;
    private ScorePanel scorePanel;
    private StatisticsPanel statisticsPanel;

    public SinglePlayerView() {
        setLayout(null);

        buildUI();
    }

    private void buildUI() {
        createGamePanel();
        createLinesPanel();
        createGameModePanel();
        createStatisticsPanel();
        createScorePanel();
        createNextPanel();
        createLevelPanel();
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

    private void createGameModePanel() {
        gameModePanel = new GameModePanel();
        gameModePanel.setBounds(55, 60, 300, 100);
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
        levelPanel.setBounds(780, 720, 250, 100);
        add(levelPanel);
    }
}
