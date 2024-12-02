package logic;

import enums.TetronimoType;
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
    private Tetronimo nextTetronimo;
    private boolean isRunning = false;

    private int lines = 0;
    private int level = 0;
    private int score = 0;

    public GameFieldModel(Controller controller) {
        this.controller = controller;

        startLogic();
    }

    private void startLogic() {
        initializeFieldData();

        activeTetronimo = TetronimoFactory.createRandomTetronimo();
        nextTetronimo = TetronimoFactory.createRandomTetronimo();
        controller.updateNextTetronimo(activeTetronimo.getTetrominoType(), nextTetronimo.getTetrominoType());
        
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
        ArrayList<Point> coordinates = activeTetronimo.getCoordinates();
        Point newPosition = new Point(activeTetronimo.getPosition().x + offsetX, activeTetronimo.getPosition().y);

        if (tetronimoCollides(coordinates, offsetX, 0)) {
            return;
        }

        removeTetronimoFromGameField(coordinates, activeTetronimo.getPosition());
        activeTetronimo.setPosition(newPosition);
        placeTetronimoOnGameField(coordinates, newPosition);

        sendFieldData();
    }

    public void removeTetronimoFromGameField(ArrayList<Point> coordinates, Point currentPosition) {
        for (Point coordinate : coordinates) {
            Point oldPosition = new Point(coordinate.x + currentPosition.x, coordinate.y + currentPosition.y);

            if (oldPosition.y >= 0) {
                fieldData[oldPosition.y][oldPosition.x].setOccupied(false);
                fieldData[oldPosition.y][oldPosition.x].setColor(Color.LIGHT_GRAY);
            }
        }
    }

    public void placeTetronimoOnGameField(ArrayList<Point> coordinates, Point currentPosition) {
        for (Point coordinate : coordinates) {
            Point newPosition = new Point(coordinate.x + currentPosition.x, coordinate.y + currentPosition.y);
            Color newColor = activeTetronimo.getTetrominoType().getColor();

            if (newPosition.y >= 0) {
                fieldData[newPosition.y][newPosition.x].setOccupied(true);
                fieldData[newPosition.y][newPosition.x].setColor(newColor);
            }
        }
    }

    public boolean tetronimoCollides(ArrayList<Point> coordinates, int offsetX, int offsetY) {
        for (Point coordinate : coordinates) {
            int x = coordinate.x + activeTetronimo.getPosition().x + offsetX;
            int y = coordinate.y + activeTetronimo.getPosition().y + offsetY;
            Point pos = new Point(x, y);

            // If the calculated position "pos" is out of bounds
            if (pos.x < 0 || pos.x >= Constants.TETRIS_WIDTH || pos.y >= Constants.TETRIS_HEIGHT) {
                return true;
            }

            // If the calculated position "pos" is already occupied and not part of the active Tetronimo
            if (pos.y >= 0 && fieldData[pos.y][pos.x].isOccupied() && !activeTetronimo.containsPosition(pos)) {
                return true;
            }
        }
        return false;
    }

    public void rotateTetronimo() {
        ArrayList<Point> coordinates = activeTetronimo.getTetrominoType().getCoordinates();
        ArrayList<Point> newCoordinates = calculateRotatedPositions(coordinates);

        // Checks if the tetronimo would collide
        if (tetronimoCollides(newCoordinates, 0, 0)) {
            return;
        }

        // If the Tetronimo is the O_Type one, it doesn't need to be rotated
        if (activeTetronimo.getTetrominoType().name().equals(TetronimoType.O_TYPE.name())) {
            return;
        }

        // Rotates the Tetronimo in the fieldData array
        removeTetronimoFromGameField(activeTetronimo.getCoordinates(), activeTetronimo.getPosition());
        activeTetronimo.rotate();
        activeTetronimo.setCoordinates(newCoordinates);
        placeTetronimoOnGameField(newCoordinates, activeTetronimo.getPosition());

        sendFieldData();
    }

    @SuppressWarnings("SuspiciousNameCombination")
    public ArrayList<Point> calculateRotatedPositions(ArrayList<Point> coordinates) {
        ArrayList<Point> newCoordinates = new ArrayList<>();

        for (Point coordinate : coordinates) {
            switch(activeTetronimo.getRotation()) {
                case UP -> newCoordinates.add(new Point(-coordinate.y, coordinate.x));
                case RIGHT -> newCoordinates.add(new Point(-coordinate.x, -coordinate.y));
                case DOWN -> newCoordinates.add(new Point(coordinate.y, -coordinate.x));
                case LEFT -> newCoordinates.add(coordinate);
            }
        }
        return newCoordinates;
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

    public boolean gameOver() {
        ArrayList<Point> coordinates = activeTetronimo.getCoordinates();

        for (Point coordinate : coordinates) {
            // Game Over
            if (coordinate.y + activeTetronimo.getPosition().y == 0) {
                tetrisTimer.stopTimer();
                isRunning = false;
                controller.gameOver();
                return true;
            }
        }
        return false;
    }

    protected void sendFieldData() {
        controller.updateGameField(fieldData);
    }

    public void changeActiveTetronimo() {
        checkForLines();
        if (gameOver()) {
            return;
        }
        activeTetronimo = nextTetronimo;
        nextTetronimo = TetronimoFactory.createRandomTetronimo();
        controller.updateNextTetronimo(activeTetronimo.getTetrominoType(), nextTetronimo.getTetrominoType());
    }

    public void softDropScoreUpdate() {
        score++;
        controller.updateSinglePlayerView(lines, level, score);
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

    public Tetronimo getNextTetronimo() {
        return nextTetronimo;
    }

    public void setNextTetronimo(Tetronimo nextTetronimo) {
        this.nextTetronimo = nextTetronimo;
    }

    public void setActiveTetronimo(Tetronimo activeTetronimo) {
        this.activeTetronimo = activeTetronimo;
    }

    public int getScore() {
        return score;
    }
}
