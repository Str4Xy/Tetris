package gui.Views.Game.Components.Panels;

import enums.GameMode;
import util.Constants;

import javax.swing.*;
import java.awt.*;

public class GameModePanel extends JPanel {

    private JLabel label;

    public GameModePanel() {
        setLayout(new BorderLayout());
        setBackground(Color.BLACK);

        initializeLabel();
    }

    private void initializeLabel() {
        label = new JLabel("", SwingConstants.CENTER);
        int fontSize = 30;

        // Sets font settings and adds the Label to the View
        label.setFont(Constants.menuFont.deriveFont(Font.PLAIN, fontSize));
        label.setForeground(Color.WHITE);
        add(label, BorderLayout.CENTER);
    }

    public void updateLabel(GameMode gameMode) {
        label.setText(gameMode.getString());
    }
}
