package util;

import java.awt.*;
import javax.swing.JComponent;

/**
 *  A wrapper Container for holding components that use a background Color
 *  containing an alpha value with some transparency.
 * <p>
 *  A Component that uses a transparent background should really have its
 *  opaque property set to false so that the area it occupies is first painted
 *  by its opaque ancestor (to make sure no painting artifacts exist). However,
 *  if the property is set to false, then most Swing components will not paint
 *  the background at all, so you lose the transparent background Color.
 * <p>
 *  These components attempt to get around this problem by doing the
 *  background painting on behalf of its contained Component, using the
 *  background Color of the Component.
 * <p>
 *  To make these Containers invisible use {@code JComponent.getParent().setVisible(false)}
 *
 *  @see <a href="https://tips4java.wordpress.com/2009/05/31/backgrounds-with-transparency/">Original Code</a>
 */
public class AlphaContainer extends JComponent
{
    private final JComponent component;

    public AlphaContainer(JComponent component)
    {
        this.component = component;
        setLayout(new BorderLayout());
        setOpaque(false);
        component.setOpaque(false);
        add( component );
    }

    public static AlphaContainer wrap(JComponent component, int x, int y, int width, int height) {
        AlphaContainer alphaContainer = new AlphaContainer(component);
        alphaContainer.setBounds(x, y, width, height);
        return alphaContainer;
    }

    /**
     *  Paint the background using the background Color of the
     *  contained component
     */
    @Override
    public void paintComponent(Graphics g)
    {
        Color color = component.getBackground();
        g.setColor(new Color(color.getRed(), color.getGreen(), color.getBlue(), color.getAlpha()));
        g.fillRect(0, 0, getWidth(), getHeight());
    }
}