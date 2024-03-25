package enums;

import java.awt.*;
import java.util.ArrayList;
import java.util.Arrays;

public enum TetrominoType {
    T_TYPE(new ArrayList<>(Arrays.asList(new Point(0, 0), new Point(-1, 0), new Point(0, -1), new Point(1, 0))), Color.GREEN);
    // TODO: Create the other 6 Tetronimo Types

    private final ArrayList<Point> coordinates;
    private final Color color;

    TetrominoType(ArrayList<Point> coordinates, Color color) {
        this.coordinates = coordinates;
        this.color = color;
    }

    public ArrayList<Point> getCoordinates() {
        return coordinates;
    }

    public Color getColor() {
        return color;
    }
}
