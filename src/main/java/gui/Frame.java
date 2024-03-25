package gui;

import util.Constants;

import javax.swing.*;
import java.awt.*;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;

public class Frame extends JFrame {

    public Frame(JPanel mainPanel) {
        initializeFrame(mainPanel);
    }

    private void initializeFrame(JPanel mainPanel) {
        setSize(new Dimension(Constants.FRAME_WIDTH, Constants.FRAME_HEIGHT));
        setContentPane(mainPanel);
        setLocationRelativeTo(null);
        setResizable(false);
        setVisible(true);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }
}