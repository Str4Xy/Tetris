package gui.Views.MenuView;

import util.Constants;

import javax.swing.*;
import java.awt.*;

public class MenuButton extends JButton {

    public MenuButton(String text) {
        setText(text);
        initializeButton();
    }

    private void initializeButton() {
        setOpaque(false);
        setBackground(new Color(0, 0, 0, 0));
        setBorder(BorderFactory.createLineBorder(Color.WHITE));
        setFocusable(false);
        // TODO: Find better way for transparent Buttons

        int menuButtonFontSize = 35;
        setFont(Constants.menuFont.deriveFont(Font.PLAIN, menuButtonFontSize));

        setForeground(Color.WHITE);
    }
}
