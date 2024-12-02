package gui.Views.LeaderBoardView.Components;

import javax.swing.*;
import javax.swing.text.AbstractDocument;
import javax.swing.text.AttributeSet;
import javax.swing.text.BadLocationException;
import javax.swing.text.DocumentFilter;
import java.awt.*;

public class NameTextField extends JTextField {

    private final Color underlineColor;
    private static final int MAX_LENGTH = 7;

    public NameTextField(Color underlineColor) {
        this.underlineColor = underlineColor;

        setOpaque(false);
        setBorder(BorderFactory.createEmptyBorder(0, 0, 2, 0));

        ((AbstractDocument) getDocument()).setDocumentFilter(new LengthDocumentFilter(MAX_LENGTH));
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        // Draw the underline
        g.setColor(underlineColor);
        g.fillRect(0, getHeight() - 15, getWidth() - 7, 2);
    }

    private static class LengthDocumentFilter extends DocumentFilter {
        private final int maxLength;

        public LengthDocumentFilter(int maxLength) {
            this.maxLength = maxLength;
        }

        @Override
        public void insertString(DocumentFilter.FilterBypass fb, int offset, String string, AttributeSet attr) throws BadLocationException {
            if ((fb.getDocument().getLength() + string.length()) <= maxLength) {
                super.insertString(fb, offset, string, attr);
            }
        }

        @Override
        public void replace(DocumentFilter.FilterBypass fb, int offset, int length, String text, AttributeSet attrs) throws BadLocationException {
            int currentLength = fb.getDocument().getLength();
            int newLength = currentLength + text.length() - length;

            if (newLength <= maxLength && !text.equals(" ")) {
                super.replace(fb, offset, length, text, attrs);
            }
        }
    }
}