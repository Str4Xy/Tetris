package gui.Views.Game.Components.Panels;

import enums.TetronimoType;
import util.Constants;

import javax.swing.*;
import java.awt.*;
import java.util.HashMap;

public class StatisticsPanel extends JPanel {

    private final JLabel[] labels = new JLabel[TetronimoType.values().length];
    private final HashMap<TetronimoType, Integer> map = new HashMap<>();

    public StatisticsPanel() {
        setLayout(null);
        setBackground(Color.BLUE);

        buildPanel();
    }

    private void buildPanel() {
        createHashMap();

        createHeaderLabel();
        createTetronimoLabels();
    }

    private void createHashMap() {
        TetronimoType[] types = TetronimoType.values();

        for (TetronimoType type : types) {
            map.put(type, 0);
        }
    }

    private void createHeaderLabel() {
        JLabel label = new JLabel("Statistics", SwingConstants.CENTER);
        int fontSize = 29;

        // Sets font settings and adds the Label to the View
        label.setFont(Constants.menuFont.deriveFont(Font.PLAIN, fontSize));
        label.setForeground(Color.WHITE);
        label.setBounds(20, 20, 320, 60);

        // TODO: Delete after development:
        label.setOpaque(true);
        label.setBackground(Color.RED);

        add(label);
    }

    private void createTetronimoLabels() {
        int fontsize = 21, y = 110;

        for (int i = 0; i < labels.length; i++) {
            labels[i] = new JLabel(buildText(i), SwingConstants.LEFT);
            labels[i].setForeground(Color.WHITE);
            labels[i].setFont(Constants.menuFont.deriveFont(Font.PLAIN, fontsize));
            labels[i].setBounds(30, y, 300, 50);
            y += 70;

            // TODO: Delete after development
            labels[i].setOpaque(true);
            labels[i].setBackground(Color.RED);

            add(labels[i]);
        }
    }

    public void increaseCounter(TetronimoType tetronimoType) {
        map.put(tetronimoType, map.get(tetronimoType) + 1);

        for (int i = 0; i < labels.length; i++) {
            if (TetronimoType.values()[i] == tetronimoType) {
                labels[i].setText(buildText(i));
            }
        }
    }

    private String buildText(int index) {
        String name = TetronimoType.values()[index].name().replace("_", "-");
        int value = map.get(TetronimoType.values()[index]);

        return String.format(name + ": %04d", value);
    }
}
