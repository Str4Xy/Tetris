package logic;

import gui.Components.Tetronimo;
import util.Constants;
import util.Controller;

import java.awt.*;
import java.util.ArrayList;

public class GameFieldModel {

    private final Controller controller;
    private Field[][] fieldData;

    private Tetronimo activeTetronimo;

    public GameFieldModel(Controller controller) {
        this.controller = controller;

        startLogic();
    }

    private void startLogic() {
        initializeFieldData();

        createNewTetronimo();
        sendFieldData();

        TetrisTimer timer = new TetrisTimer(this);
        timer.execute();
    }

    private void initializeFieldData() {
        fieldData = new Field[Constants.TETRIS_HEIGHT][Constants.TETRIS_WIDTH];

        for (int i = 0; i < fieldData.length; i++) {
            for (int j = 0; j < fieldData[0].length; j++) {
                fieldData[i][j] = new Field(false, Color.LIGHT_GRAY);
            }
        }
    }

    public void moveTetronimoOnXAxis(int offset) {
        if (tetronimoHitsWall(offset)) {
            System.out.println("Tetronimo hits wall");
            return;
        }

        ArrayList<Point> positions = activeTetronimo.getTetrominoType().getCoordinates();
        Point newPosition = new Point(activeTetronimo.getPosition().x + offset, activeTetronimo.getPosition().y);

        removeTetronimoFromGameField(positions, activeTetronimo.getPosition());
        activeTetronimo.setPosition(newPosition);
        placeTetronimoOnGameField(positions, newPosition);

        sendFieldData();
    }

    public void removeTetronimoFromGameField(ArrayList<Point> positions, Point current) {
        for (Point position : positions) {
            Point oldPos = new Point(position.x + current.x, position.y + current.y);

            fieldData[oldPos.y][oldPos.x].setOccupied(false);
            fieldData[oldPos.y][oldPos.x].setColor(Color.LIGHT_GRAY);
        }
    }

    public void placeTetronimoOnGameField(ArrayList<Point> positions, Point current) {
        for (Point position : positions) {
            Point newPos = new Point(position.x + current.x, position.y + current.y);
            Color newColor = activeTetronimo.getTetrominoType().getColor();

            fieldData[newPos.y][newPos.x].setOccupied(true);
            fieldData[newPos.y][newPos.x].setColor(newColor);
        }
    }

    public boolean tetronimoHitsGround() {
        ArrayList<Point> positions = activeTetronimo.getTetrominoType().getCoordinates();

        for (Point position : positions) {
            // Gets the Point below the current position
            int currentX = position.x + activeTetronimo.getPosition().x;
            int belowY = position.y + activeTetronimo.getPosition().y + 1;
            Point below = new Point(currentX, belowY);

            if (below.y >= Constants.TETRIS_HEIGHT) {
                return true;
            }

            if (fieldData[below.y][below.x].isOccupied() && !activeTetronimo.containsPosition(below)) {
                return true;
            }
        }
        return false;
    }

    // TODO: Refactor code and combine these two methods, because of their similarity

    public boolean tetronimoHitsWall(int offset) {
        ArrayList<Point> positions = activeTetronimo.getTetrominoType().getCoordinates();

        for (Point position : positions) {
            int newX = position.x + activeTetronimo.getPosition().x + offset;
            int currentY = position.y + activeTetronimo.getPosition().y;
            Point nextTo = new Point(newX, currentY);

            if (nextTo.x < 0 || nextTo.x >= Constants.TETRIS_WIDTH) {
                return true;
            }

            if (fieldData[nextTo.y][nextTo.x].isOccupied() && !activeTetronimo.containsPosition(nextTo)) {
                return true;
            }
        }
        return false;
    }

    protected void sendFieldData() {
        controller.updateGameField(fieldData);

        if (tetronimoHitsGround()) {
            System.out.println("Tetronimo Hit ground!");
            createNewTetronimo();
            sendFieldData();
        }
    }

    private void createNewTetronimo() {
        System.out.println("Creating new Tetronimo!");
        activeTetronimo = TetronimoFactory.createRandomTetronimo();

        for (Point point : activeTetronimo.getTetrominoType().getCoordinates()) {
            Point position = new Point(activeTetronimo.getPosition().x + point.x, activeTetronimo.getPosition().y + point.y);

            fieldData[position.y][position.x].setOccupied(true);
            fieldData[position.y][position.x].setColor(activeTetronimo.getTetrominoType().getColor());
        }
    }

    public Tetronimo getActiveTetronimo() {
        return activeTetronimo;
    }
}
