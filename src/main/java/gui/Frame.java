package gui;

import util.Constants;

import javax.swing.*;
import java.awt.*;

public class Frame extends JFrame {

    public Frame(JPanel mainPanel) {
        initializeFrame(mainPanel);
    }

    private void initializeFrame(JPanel mainPanel) {
        setPreferredSize(new Dimension(Constants.FRAME_WIDTH, Constants.FRAME_HEIGHT));
        setContentPane(mainPanel);
        setLocationRelativeTo(null);
        setMinimumSize(new Dimension(Constants.FRAME_WIDTH, Constants.FRAME_HEIGHT));
        setVisible(true);
    }
}
