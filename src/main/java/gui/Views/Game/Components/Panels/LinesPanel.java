package gui.Views.Game.Components.Panels;

import util.Constants;

import javax.sound.sampled.Line;
import javax.swing.*;
import java.awt.*;

public class LinesPanel extends JPanel {

    private JLabel lines;

    public LinesPanel() {
        setLayout(new BorderLayout());
        setBackground(Color.BLACK);

        initializeLabel();
    }

    private void initializeLabel() {
        lines = new JLabel("Lines: 0000", SwingConstants.CENTER);
        int fontSize = 25;

        // Sets font settings and adds the Label to the View
        lines.setFont(Constants.menuFont.deriveFont(Font.PLAIN, fontSize));
        lines.setForeground(Color.WHITE);
        add(lines, BorderLayout.CENTER);
    }

    public void updateLabel(int linesCount) {
        String formattedLines = String.format("Lines: %04d", linesCount);
        lines.setText(formattedLines);
    }
}