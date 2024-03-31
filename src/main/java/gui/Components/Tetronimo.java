package gui.Components;

import enums.Rotation;
import enums.TetronimoType;
import util.Constants;

import java.awt.*;
import java.util.ArrayList;

public class Tetronimo {

    private TetronimoType tetronimoType;
    private Point position = new Point(Constants.TETRONIMO_START_POS_X, Constants.TETRONIMO_START_POS_Y);
    private ArrayList<Point> coordinates;
    private Rotation rotation = Rotation.UP;

    public Tetronimo(TetronimoType tetronimoType) {
        this.tetronimoType = tetronimoType;
        coordinates = tetronimoType.getCoordinates();
    }

    public boolean containsPosition(Point position) {
        for (Point coordinate : coordinates) {
            int x = this.position.x + coordinate.x;
            int y = this.position.y + coordinate.y;

            if (position.x == x && position.y == y) {
                return true;
            }
        }
        return false;
    }

    public void rotate() {
        switch(rotation) {
            case UP -> rotation = Rotation.RIGHT;
            case RIGHT -> rotation = Rotation.DOWN;
            case DOWN -> rotation = Rotation.LEFT;
            case LEFT -> rotation = Rotation.UP;
        }
    }

    //------------------------------- Getter and Setter --------------------------------//

    public TetronimoType getTetrominoType() {
        return tetronimoType;
    }

    public void setTetrominoType(TetronimoType tetronimoType) {
        this.tetronimoType = tetronimoType;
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

    public ArrayList<Point> getCoordinates() {
        return coordinates;
    }

    public void setCoordinates(ArrayList<Point> coordinates) {
        this.coordinates = coordinates;
    }
}
