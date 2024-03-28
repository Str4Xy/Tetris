package gui.Components.Panels;

import util.Constants;

import javax.swing.*;
import java.awt.*;

public class ScorePanel extends JPanel {

    private JLabel topScore;
    private JLabel currentScore;

    public ScorePanel() {
        setLayout(null);
        setBackground(Color.YELLOW);

        initializeLabels();
    }

    private void initializeLabels() {
        createTopScoreLabel();
        createCurrentScoreLabel();
    }

    private void createTopScoreLabel() {
        int fontSize = 23;

        JLabel top = new JLabel("Top:", SwingConstants.LEFT);
        top.setFont(Constants.menuFont.deriveFont(Font.PLAIN, fontSize));
        top.setBounds(10, 10, 200, 50);
        top.setForeground(Color.WHITE);

        topScore = new JLabel(" XXXXXX", SwingConstants.LEFT);
        topScore.setFont(Constants.menuFont.deriveFont(Font.PLAIN, fontSize));
        topScore.setBounds(10, 60, 200, 50);
        topScore.setForeground(Color.WHITE);

        // DELETE:
        top.setOpaque(true);
        topScore.setOpaque(true);
        top.setBackground(Color.BLACK);
        topScore.setBackground(Color.RED);

        add(top);
        add(topScore);
    }

    private void createCurrentScoreLabel() {
        int fontSize = 23;

        JLabel score = new JLabel("Score:", SwingConstants.LEFT);
        score.setFont(Constants.menuFont.deriveFont(Font.PLAIN, fontSize));
        score.setBounds(10, 130, 200, 50);
        score.setForeground(Color.WHITE);

        currentScore = new JLabel(" 000000", SwingConstants.LEFT);
        currentScore.setFont(Constants.menuFont.deriveFont(Font.PLAIN, fontSize));
        currentScore.setBounds(10, 180, 200, 50);
        currentScore.setForeground(Color.WHITE);

        // DELETE:
        score.setOpaque(true);
        currentScore.setOpaque(true);
        score.setBackground(Color.BLACK);
        currentScore.setBackground(Color.RED);

        add(score);
        add(currentScore);
    }

    public void updateLabel(int score) {
        System.out.println("Updating label to score: " + score);
        String formattedLines = String.format(" %06d", score);
        currentScore.setText(formattedLines);
    }
}
