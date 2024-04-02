package gui.Views.LeaderBoardView.Components;

import javax.swing.*;
import javax.swing.plaf.basic.BasicLabelUI;
import java.awt.*;

/**
 * @see <a href="https://stackoverflow.com/questions/65119288/redrawing-a-jlabel-to-get-a-gradient-painted-text">Original Code</a>
 */
public class CustomLabelUI extends BasicLabelUI {

    @Override
    protected void paintEnabledText(JLabel l, Graphics g, String s, int textX, int textY) {
        if (l instanceof GradientLabel gl) {
            Graphics2D g2d = (Graphics2D) g;
            Font f = gl.getFont();
            int h = gl.getFontMetrics(f).getHeight();

            // Define gradient stops
            float[] fractions = {0.0f, 0.8f};

            // Define gradient colors
            Color[] colors = {gl.getColor1(), gl.getColor2()};

            // Create gradient paint
            LinearGradientPaint gp = new LinearGradientPaint(
                    textX, textY, textX, Math.abs(textY - h),
                    fractions, colors);

            g2d.setPaint(gp);
            g2d.drawString(s, textX, textY);
        } else {
            super.paintEnabledText(l, g, s, textX, textY);
        }
    }


}