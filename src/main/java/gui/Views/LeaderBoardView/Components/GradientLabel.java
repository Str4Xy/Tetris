package gui.Views.LeaderBoardView.Components;

import javax.swing.*;
import java.awt.*;

/**
 * @see <a href="https://stackoverflow.com/questions/65119288/redrawing-a-jlabel-to-get-a-gradient-painted-text">Original Code</a>
 */
public class GradientLabel extends JLabel {

    private Color color1;
    private Color color2;

    public GradientLabel(String text, Color color1, Color color2) {
        this.color1 = color1;
        this.color2 = color2;

        setText(text);
        this.setOpaque(false);
        setUI(new CustomLabelUI());
    }

    //----------------------------------------- Getter and Setter --------------------------------------//

    public Color getColor1() {
        return color1;
    }

    public void setColor1(Color color1) {
        this.color1 = color1;
    }

    public Color getColor2() {
        return color2;
    }

    public void setColor2(Color color2) {
        this.color2 = color2;
    }
}
