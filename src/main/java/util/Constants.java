package util;

import java.awt.*;
import java.io.InputStream;

public class Constants {
    public static final int FRAME_WIDTH = 1920;
    public static final int FRAME_HEIGHT = 1080;

    public static final String MENU_VIEW_CARD = "MenuView";
    public static final String LEADER_BOARD_VIEW = "LeaderBoardView";
    public static final String SINGLE_PLAYER_VIEW_CARD = "SinglePlayerView";


    public static final int SINGLE_PLAYER_VIEW_WIDTH = 1200;
    public static final int SINGLE_PLAYER_VIEW_HEIGHT = 900;

    public static final int TETRIS_WIDTH = 10;
    public static final int TETRIS_HEIGHT = 24;

    public static final int TETRONIMO_START_POS_X = 5;
    public static final int TETRONIMO_START_POS_Y = -3;

    public static final Color GOLD = new Color(255, 215,0);
    public static final Color SILVER = new Color(100, 100, 100);
    public static final Color BRONZE = new Color(184, 115, 51);
    public static final Color TRANSLUCENT_BLACK = new Color(0, 0, 0, 125);

    public static final int[] SCORE_ADJACENT_LINES = {40, 100, 300, 1200};

    public static final String SCORES_FILE = "saves/scores.txt";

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
