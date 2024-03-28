package logic;

import enums.TetrominoType;
import gui.Components.Tetronimo;
import util.Constants;
import util.Controller;

import java.awt.*;
import java.util.ArrayList;

public class GameFieldModel {

    private final Controller controller;
    private TetrisTimer tetrisTimer;

    private Field[][] fieldData;
    private Tetronimo activeTetronimo;
    private boolean isRunning = false;

    int lines = 0, level = 0, score = 0;

    public GameFieldModel(Controller controller) {
        this.controller = controller;

        startLogic();
    }

    private void startLogic() {
        initializeFieldData();

        createNewTetronimo();
        sendFieldData();

        tetrisTimer = new TetrisTimer(this);
        tetrisTimer.execute();

        isRunning = true;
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

            if (oldPos.y >= 0) {
                fieldData[oldPos.y][oldPos.x].setOccupied(false);
                fieldData[oldPos.y][oldPos.x].setColor(Color.LIGHT_GRAY);
            }
        }
    }

    public void placeTetronimoOnGameField(ArrayList<Point> positions, Point current) {
        for (Point position : positions) {
            Point newPos = new Point(position.x + current.x, position.y + current.y);
            Color newColor = activeTetronimo.getTetrominoType().getColor();

            if (newPos.y >= 0) {
                fieldData[newPos.y][newPos.x].setOccupied(true);
                fieldData[newPos.y][newPos.x].setColor(newColor);
            }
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

            if (nextTo.y >= 0 && fieldData[nextTo.y][nextTo.x].isOccupied() && !activeTetronimo.containsPosition(nextTo)) {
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

        // If the Tetronimo is the O_Type one, it doesn't need to be rotated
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

    public void checkForLines() {
        int adjacentLines = 0;

        // Iterates from downside of the array upwards
        for (int i = Constants.TETRIS_HEIGHT - 1; i >= 0; i--) {
            boolean lineOccupied = true;
            // Checks every line, if every cell within the line is occupied, the line has to be removed
            for (int j = 0; j < Constants.TETRIS_WIDTH; j++) {

                // If a grid cell isn't occupied
                if (!fieldData[i][j].isOccupied()) {
                    lineOccupied = false;

                    if (adjacentLines > 0) {
                        score += calculateScore(adjacentLines);
                        controller.updateSinglePlayerView(lines, level, score);
                        adjacentLines = 0;
                    }
                    break;
                }
            }

            if (lineOccupied) {
                fallDown(i++);
                adjacentLines++;
                lines++;
                updateLevel();
            }
        }
    }

    private int calculateScore(int adjLines) {
        return Constants.SCORE_ADJACENT_LINES[adjLines - 1] * (level + 1);
    }

    private void fallDown(int line) {
        for (int i = 0; i < Constants.TETRIS_WIDTH; i++) {
            fieldData[line][i].setOccupied(false);
            fieldData[line][i].setColor(Color.LIGHT_GRAY);

            for (int j = line - 1; j > 0; j--) {
                fieldData[j + 1][i].setOccupied(fieldData[j][i].isOccupied());
                fieldData[j + 1][i].setColor(fieldData[j][i].getColor());
            }
        }
    }

    private void updateLevel() {
        if (lines / 10 > level) {
            level = lines / 10;
            tetrisTimer.calculateFallTime(level);
        }
    }

    public void softDrop(boolean softDropActive) {
        tetrisTimer.setSoftDropActive(softDropActive);
        tetrisTimer.calculateFallTime(level);
    }

    public void checkGameOver() {
        ArrayList<Point> positions = activeTetronimo.getTetrominoType().getCoordinates();

        for (Point position : positions) {
            // Game Over
            if (position.y + activeTetronimo.getPosition().y == 0) {
                tetrisTimer.stopTimer();
                isRunning = false;
                return;
            }
        }
    }

    protected void sendFieldData() {
        controller.updateGameField(fieldData);
    }

    public void createNewTetronimo() {
        activeTetronimo = TetronimoFactory.createRandomTetronimo();
    }

    //--------------------------------------- Getter and Setter ------------------------------//

    public Tetronimo getActiveTetronimo() {
        return activeTetronimo;
    }

    public boolean isRunning() {
        return isRunning;
    }

    public void setRunning(boolean running) {
        isRunning = running;
    }
}
