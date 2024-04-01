package gui.Dialogs;

import gui.Views.Game.SinglePlayerView.SinglePlayerView;
import util.Constants;

import javax.swing.*;
import java.awt.*;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;

public class GameOverDialog extends JDialog {

    private SinglePlayerView view;
    private JPanel mainPanel = new JPanel();

    public GameOverDialog(SinglePlayerView view) {
        this.view = view;

        setDialogSettings();
        addListeners();
        createMainPanel();
        createGameOverLabel();
        createInstructionLabel();
    }

    private void setDialogSettings() {
        setModal(true);
        setSize(new Dimension(500, 300));
        setLocationRelativeTo(view);
        setTitle("Game Over");
    }

    private void addListeners() {
        addKeyListener(new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent e) {
                if (e.getKeyCode() == KeyEvent.VK_K) {
                    view.endGame();
                    dispose();
                }
            }
        });

        addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent e) {
                view.endGame();
                dispose();
            }
        });
    }

    private void createMainPanel() {
        mainPanel.setBackground(Color.BLACK);
        mainPanel.setLayout(null);
        add(mainPanel, BorderLayout.CENTER);
    }

    private void createGameOverLabel() {
        JLabel gameOver = new JLabel("Game Over", SwingConstants.CENTER);
        gameOver.setForeground(Color.WHITE);
        gameOver.setFont(Constants.menuFont.deriveFont(Font.PLAIN, 44));
        gameOver.setBounds(0, 30, 480, 100);

        mainPanel.add(gameOver);
    }

    private void createInstructionLabel() {
        JLabel instruction = new JLabel("Press 'K' to enter highscore", SwingConstants.CENTER);
        instruction.setForeground(Color.WHITE);
        instruction.setFont(Constants.menuFont.deriveFont(Font.PLAIN, 15));
        instruction.setBounds(15, 150, 460, 50);

        mainPanel.add(instruction);
    }
}