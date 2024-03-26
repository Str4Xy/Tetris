package util;

import java.awt.*;
import java.io.InputStream;

public class Constants {
    public static final int FRAME_WIDTH = 1920;
    public static final int FRAME_HEIGHT = 1080;

    public static final int SINGLE_PLAYER_VIEW_WIDTH = 1200;
    public static final int SINGLE_PLAYER_VIEW_HEIGHT = 900;

    public static final int TETRIS_WIDTH = 10;
    public static final int TETRIS_HEIGHT = 24;

    // The amount of milliseconds, until the active Tetronimo moves downwards
    public static final int TETRIS_TIMER = 300;

    public static final int TETRONIMO_START_POS_X = 5;
    public static final int TETRONIMO_START_POS_Y = -3;

    public static Font menuFont;

    static {
        try {
            InputStream is = Constants.class.getResourceAsStream("/fs-tetrisy.ttf");
            assert is != null;
            menuFont = Font.createFont(Font.TRUETYPE_FONT, is);
        } catch (Exception e) {
            e.printStackTrace();
            // Provide a default font in case of failure
            menuFont = new Font("Arial", Font.PLAIN, 12); // or any other default font
        }
    }
}
