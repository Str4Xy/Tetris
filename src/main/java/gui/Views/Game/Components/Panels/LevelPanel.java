package gui.Views.Game.Components.Panels;

import util.Constants;

import javax.swing.*;
import java.awt.*;

public class LevelPanel extends JPanel {

    private JLabel label;

    public LevelPanel() {
        setBackground(Color.DARK_GRAY);
        setLayout(new BorderLayout());

        initializeLabel();
    }

    private void initializeLabel() {
        label = new JLabel("Level: 00", SwingConstants.CENTER);
        int fontSize = 25;

        // Sets font settings and adds the Label to the View
        label.setFont(Constants.menuFont.deriveFont(Font.PLAIN, fontSize));
        label.setForeground(Color.WHITE);
        add(label, BorderLayout.CENTER);
    }

    public void updateLabel(int level) {
        String formattedLines = String.format("Level: %02d", level);
        label.setText(formattedLines);
    }
}
