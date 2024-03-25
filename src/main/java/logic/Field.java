package logic;

import java.awt.*;

public class Field {

    private boolean occupied;
    private Color color;

    public Field(boolean occupied, Color color) {
        this.occupied = occupied;
        this.color = color;
    }

    //----------------------------------- Getter and Setter ----------------------------------//

    public boolean isOccupied() {
        return occupied;
    }

    public void setOccupied(boolean occupied) {
        this.occupied = occupied;
    }

    public Color getColor() {
        return color;
    }

    public void setColor(Color color) {
        this.color = color;
    }
}
