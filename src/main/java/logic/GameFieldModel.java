package logic;

import enums.TetrominoType;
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

    public void moveTetronimoOnXAxis(int offsetX) {
        ArrayList<Point> positions = activeTetronimo.getTetrominoType().getCoordinates();
        Point newPosition = new Point(activeTetronimo.getPosition().x + offsetX, activeTetronimo.getPosition().y);

        if (tetronimoCollides(positions, offsetX, 0)) {
            System.out.println("Tetronimo hits wall");
            return;
        }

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

    public boolean tetronimoCollides(ArrayList<Point> positions, int offsetX, int offsetY) {
        for (Point position : positions) {
            int newX = position.x + activeTetronimo.getPosition().x + offsetX;
            int currentY = position.y + activeTetronimo.getPosition().y + offsetY;
            Point nextTo = new Point(newX, currentY);

            if (nextTo.x < 0 || nextTo.x >= Constants.TETRIS_WIDTH || nextTo.y >= Constants.TETRIS_HEIGHT) {
                return true;
            }

            if (fieldData[nextTo.y][nextTo.x].isOccupied() && !activeTetronimo.containsPosition(nextTo)) {
                return true;
            }
        }
        return false;
    }

    @SuppressWarnings("SuspiciousNameCombination")
    public void rotateTetronimo() {
        ArrayList<Point> positions = activeTetronimo.getTetrominoType().getCoordinates();
        ArrayList<Point> newPositions = new ArrayList<>();

        // Calculates the rotated positions
        for (Point position : positions) {
            newPositions.add(new Point(-position.y, position.x));
        }

        // Checks if the tetronimo would collide
        if (tetronimoCollides(newPositions, 0, 0)) {
            return;
        }

        // If the Tetronimo is the O_Type one, it doesnt need to be rotated
        if (activeTetronimo.getTetrominoType().name().equals(TetrominoType.O_TYPE.name())) {
            return;
        }

        // Rotates the Tetronimo in the fieldData array
        removeTetronimoFromGameField(positions, activeTetronimo.getPosition());
        positions.clear();
        positions.addAll(newPositions);
        placeTetronimoOnGameField(positions, activeTetronimo.getPosition());

        sendFieldData();
    }

    protected void sendFieldData() {
        controller.updateGameField(fieldData);
    }

    public void createNewTetronimo() {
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
