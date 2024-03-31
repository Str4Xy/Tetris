package enums;

import java.awt.*;
import java.util.ArrayList;
import java.util.Arrays;

public enum TetronimoType {
    T_TYPE(new ArrayList<>(Arrays.asList(new Point(0, 0), new Point(-1, 0), new Point(1, 0), new Point(0, -1))), Color.MAGENTA),
    I_TYPE(new ArrayList<>(Arrays.asList(new Point(0, 0), new Point(0, -1), new Point(0, 1), new Point(0, 2))), Color.CYAN),
    O_TYPE(new ArrayList<>(Arrays.asList(new Point(0, 0), new Point(1, 0), new Point(1, 1), new Point(0, 1))), Color.YELLOW),
    J_TYPE(new ArrayList<>(Arrays.asList(new Point(0, 0), new Point(0, -1), new Point(0, 1), new Point(-1, 1))), Color.BLUE),
    L_TYPE(new ArrayList<>(Arrays.asList(new Point(0, 0), new Point(0, -1), new Point(0, 1), new Point(1, 1))), Color.ORANGE),
    S_TYPE(new ArrayList<>(Arrays.asList(new Point(0, 0), new Point(0, -1), new Point(1, -1), new Point(-1, 0))), Color.GREEN),
    Z_TYPE(new ArrayList<>(Arrays.asList(new Point(0, 0), new Point(-1, -1), new Point(0, -1), new Point(1, 0))), Color.RED);


    private final ArrayList<Point> coordinates;
    private final Color color;

    TetronimoType(ArrayList<Point> coordinates, Color color) {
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
