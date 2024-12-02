package gui.Views.MenuView;

import enums.GameMode;
import util.Constants;
import util.Controller;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class ButtonBox extends JPanel {

    private final Controller controller;

    private MenuButton start, options, leaderboard, exit;
    private MenuButton singlePlayer, back;

    public ButtonBox(Controller controller) {
        setLayout(null);
        this.controller = controller;
        setOpaque(false);

        createStartButton();
        createOptionsButton();
        createLeaderboardButton();
        createExitButton();
        createSinglePlayerButton();
        createBackButton();
    }

    private void createStartButton() {
        start = new MenuButton("Start Game");
        start.setBounds(150, 50, 500, 100);

        start.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                start.setVisible(false);
                options.setVisible(false);
                leaderboard.setVisible(false);
                exit.setVisible(false);

                singlePlayer.setVisible(true);
                back.setVisible(true);
            }
        });
        add(start);
    }

    private void createOptionsButton() {
        options = new MenuButton("Options");
        options.setBounds(150, 200, 500, 100);
        add(options);
    }

    private void createLeaderboardButton() {
        leaderboard = new MenuButton("Leaderboard");
        leaderboard.setBounds(150, 350, 500, 100);
        leaderboard.addActionListener(e -> controller.showCard(Constants.LEADER_BOARD_VIEW));

        add(leaderboard);
    }

    private void createExitButton() {
        exit = new MenuButton("Exit Game");
        exit.setBounds(150, 500, 500, 100);

        exit.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                System.exit(0);
            }
        });

        add(exit);
    }
    private void createSinglePlayerButton() {
        singlePlayer = new MenuButton("1 Player");
        singlePlayer.setBounds(150, 50, 500, 100);
        singlePlayer.setVisible(false);

        singlePlayer.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                // TODO: Create Buttons for different GameModes
                controller.startSinglePlayerGame(GameMode.A_TYPE);
            }
        });

        add(singlePlayer);
    }

    private void createBackButton() {
        back = new MenuButton("Back to menu");
        back.setBounds(150, 500, 500, 100);
        back.setVisible(false);

        back.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                start.setVisible(true);
                options.setVisible(true);
                leaderboard.setVisible(true);
                exit.setVisible(true);

                singlePlayer.setVisible(false);
                back.setVisible(false);
            }
        });

        add(back);
    }

    public void resetMenu() {
        start.setVisible(true);
        options.setVisible(true);
        leaderboard.setVisible(true);
        exit.setVisible(true);

        singlePlayer.setVisible(false);
        back.setVisible(false);
    }
}
