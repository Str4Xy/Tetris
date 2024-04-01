package gui.Views.Game.Components.Panels;

import enums.TetronimoType;
import util.Constants;

import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;

public class NextPanel extends JPanel {

    private final static int ROWS = 4;
    private final static int COLS = 3;

    private JPanel[][] nextField;

    public NextPanel() {
        setLayout(new BorderLayout());
        setBackground(Color.GREEN);

        initializeLabel();
        initializeDisplayPanel();
        initializeSidePanels();
    }

    private void initializeLabel() {
        JLabel label = new JLabel("Next:", SwingConstants.CENTER);
        int fontSize = 25;

        label.setPreferredSize(new Dimension(150, 55));
        label.setFont(Constants.menuFont.deriveFont(Font.PLAIN, fontSize));
        label.setForeground(Color.WHITE);

        label.setOpaque(true);
        label.setBackground(Color.RED);

        add(label, BorderLayout.NORTH);
    }

    private void initializeDisplayPanel() {
        JPanel nextDisplay = new JPanel(new GridLayout(ROWS, COLS));
        nextDisplay.setBorder(BorderFactory.createLineBorder(Color.BLUE, 10));
        nextField = new JPanel[ROWS][COLS];

        for (int i = 0; i < ROWS; i++) {
            for (int j = 0; j < COLS; j++) {
                nextField[i][j] = new JPanel();
                nextField[i][j].setBackground(Color.LIGHT_GRAY);
                nextField[i][j].setBorder(BorderFactory.createLoweredSoftBevelBorder());
                nextDisplay.add(nextField[i][j]);
            }
        }
        add(nextDisplay, BorderLayout.CENTER);
    }

    private void initializeSidePanels() {
        JPanel right = new JPanel();
        right.setBackground(Color.YELLOW);
        right.setPreferredSize(new Dimension(20, 0));

        JPanel left = new JPanel();
        left.setBackground(Color.YELLOW);
        left.setPreferredSize(new Dimension(20, 0));

        JPanel down = new JPanel();
        down.setBackground(Color.YELLOW);
        down.setPreferredSize(new Dimension(0, 18));

        add(right, BorderLayout.EAST);
        add(left, BorderLayout.WEST);
        add(down, BorderLayout.SOUTH);
    }

    public void displayTetronimo(TetronimoType tetronimoType) {
        clearDisplay();

        ArrayList<Point> positions = tetronimoType.getCoordinates();
        Point fieldPosition = definePositionOnField(tetronimoType);

        for (Point position : positions) {
            int x = position.x + fieldPosition.x;
            int y = position.y + fieldPosition.y;

            nextField[y][x].setBackground(tetronimoType.getColor());
        }
    }

    private void clearDisplay() {
        for (int i = 0; i < ROWS; i++) {
            for (int j = 0; j < COLS; j++) {
                nextField[i][j].setBackground(Color.LIGHT_GRAY);
            }
        }
    }

    private Point definePositionOnField(TetronimoType tetronimoType) {
        if (tetronimoType == TetronimoType.O_TYPE || tetronimoType == TetronimoType.I_TYPE) {
            return new Point(1, 1);
        }
        return new Point(1, 2);
    }
}
