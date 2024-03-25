package gui.Components;

import enums.Rotation;
import enums.TetrominoType;

import java.awt.*;
import java.util.ArrayList;

public class Tetronimo {

    private TetrominoType tetrominoType;
    private Point position;
    private Rotation rotation = Rotation.UP;

    public Tetronimo(TetrominoType tetrominoType, Point position) {
        this.tetrominoType = tetrominoType;
        this.position = position;
    }

    public boolean containsPosition(Point position) {
        ArrayList<Point> points = tetrominoType.getCoordinates();

        for (Point point : points) {
            int x = this.position.x + point.x;
            int y = this.position.y + point.y;

            if (position.x == x && position.y == y) {
                return true;
            }
        }
        return false;
    }

    //------------------------------- Getter and Setter --------------------------------//

    public TetrominoType getTetrominoType() {
        return tetrominoType;
    }

    public void setTetrominoType(TetrominoType tetrominoType) {
        this.tetrominoType = tetrominoType;
    }

    public Point getPosition() {
        return position;
    }

    public void setPosition(Point position) {
        this.position = position;
    }

    public Rotation getRotation() {
        return rotation;
    }

    public void setRotation(Rotation rotation) {
        this.rotation = rotation;
    }
}
