package util;

import enums.GameMode;
import enums.TetronimoType;
import gui.Views.LeaderBoardView.LeaderboardView;
import gui.Frame;
import gui.Views.MenuView.MenuView;
import gui.Views.Game.SinglePlayerView.SinglePlayerView;
import logic.Field;
import logic.GameFieldModel;

import javax.swing.*;
import java.awt.*;
import java.awt.event.KeyListener;

public class Controller {

    private Frame frame;
    private final JPanel mainPanel;
    private final CardLayout cardLayout;

    private MenuView menuView;
    private SinglePlayerView singlePlayerView;
    private LeaderboardView leaderboardView;

    private GameFieldModel gameFieldModel;
    private GameKeyListener gameKeyListener;

    public Controller() {
        cardLayout = new CardLayout();
        mainPanel = new JPanel(cardLayout);
    }

    public void startGUI() {
        createMenuView();
        createHighScoreView();
        cardLayout.show(mainPanel, "MenuView");

        // Creates the JFrame and shows it
        frame = new Frame(mainPanel);
    }

    private void createMenuView() {
        menuView = new MenuView(this);
        mainPanel.add(menuView, Constants.MENU_VIEW_CARD);
    }

    private void createHighScoreView() {
        leaderboardView = new LeaderboardView(this);
        mainPanel.add(leaderboardView, Constants.LEADER_BOARD_VIEW);
    }

    public void startSinglePlayerGame(GameMode gameMode) {
        singlePlayerView = new SinglePlayerView(gameMode, this);
        mainPanel.add(singlePlayerView, Constants.SINGLE_PLAYER_VIEW_CARD);

        frame.setSize(new Dimension(Constants.SINGLE_PLAYER_VIEW_WIDTH, Constants.SINGLE_PLAYER_VIEW_HEIGHT));
        frame.repaint();

        gameFieldModel = new GameFieldModel(this);
        gameKeyListener = new GameKeyListener(gameFieldModel);
        frame.addKeyListener(gameKeyListener);
        frame.requestFocusInWindow();

        cardLayout.show(mainPanel, Constants.SINGLE_PLAYER_VIEW_CARD);
    }

    public void endGame(String cardName) {
        frame.setSize(new Dimension(Constants.FRAME_WIDTH, Constants.FRAME_HEIGHT));
        leaderboardView.prepare(gameFieldModel.getScore());
        frame.removeKeyListener(gameKeyListener);
        removeCard();
        showCard(cardName);
    }

    public void showCard(String cardName) {
        cardLayout.show(mainPanel, cardName);
    }

    public void removeCard() {
        mainPanel.remove(singlePlayerView);
    }

    public void gameOver() {
        singlePlayerView.showGameOver();
    }

    public void resetMenuView() {
        menuView.resetMenu();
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