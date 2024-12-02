package gui.Views.LeaderBoardView.Components;

import util.Constants;

import javax.swing.*;
import java.awt.*;

public class NamePanel extends JPanel {

    private NameTextField textField;
    private JLabel nameLabel;

    public NamePanel() {
       setLayout(null);
       setBackground(Constants.TRANSLUCENT_BLACK);

       createNameLabel();
       createTextField();
    }

    private void createNameLabel() {
        nameLabel = new JLabel("Name:", SwingConstants.CENTER);
        nameLabel.setForeground(Color.WHITE);
        nameLabel.setFont(Constants.menuFont.deriveFont(Font.PLAIN, 40));
        nameLabel.setBounds(0, 0, 250, 100);

        add(nameLabel);
    }

    private void createTextField() {
        textField = new NameTextField(Color.WHITE);
        textField.setBounds(250, 0, 350, 100);
        textField.setHorizontalAlignment(JTextField.CENTER);
        textField.setForeground(Color.WHITE);
        textField.setFont(Constants.menuFont.deriveFont(Font.PLAIN, 40));

        add(textField);
    }

    public String getNameInTextField() {
        return textField.getText();
    }
}
