package gui;

import util.Constants;

import javax.swing.*;
import java.awt.*;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;

public class Frame extends JFrame {

    private boolean fullScreenMode = false;

    public Frame(JPanel mainPanel) {
        initializeFrame(mainPanel);
        addKeyListenerToFrame();
    }

    private void initializeFrame(JPanel mainPanel) {
        setSize(new Dimension(Constants.FRAME_WIDTH, Constants.FRAME_HEIGHT));
        setContentPane(mainPanel);
        setLocationRelativeTo(null);
        setVisible(true);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }

    private void toggleFullScreenMode() {
        fullScreenMode = !fullScreenMode;
        dispose(); // Dispose the frame to apply changes
        setUndecorated(fullScreenMode); // Toggle undecorated state
        setExtendedState(fullScreenMode ? JFrame.MAXIMIZED_BOTH : JFrame.NORMAL); // Toggle fullscreen state
        setVisible(true); // Show the frame again
    }

    private void addKeyListenerToFrame() {
        addKeyListener(new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent e) {
                if (e.getKeyCode() == KeyEvent.VK_F11) {
                    toggleFullScreenMode();
                }
            }
        });
    }
}