package logic;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;

public class TetrisTimer extends SwingWorker<Void, Void> {

    public final static int DEFAULT_FALL_TIME = 1000;
    public final static int SOFT_DROP_TIME = 25;

    private final GameFieldModel gameFieldModel;

    private Timer timer;
    private int fallTime = DEFAULT_FALL_TIME;

    private boolean softDropActive;

    public TetrisTimer(GameFieldModel gameFieldModel) {
        this.gameFieldModel = gameFieldModel;
    }

    @Override
    protected Void doInBackground() {
        timer = new Timer(fallTime, new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                moveTetronimoOnFieldData();
                publish();
            }
        });

        timer.start();
        return null;
    }

    @Override
    protected void process(java.util.List<Void> chunks) {
        System.out.println(gameFieldModel.getActiveTetronimo().getPosition());
        gameFieldModel.sendFieldData();
    }

    private void moveTetronimoOnFieldData() {
        ArrayList<Point> positions = gameFieldModel.getActiveTetronimo().getTetrominoType().getCoordinates();
        Point currentPos = gameFieldModel.getActiveTetronimo().getPosition();
        Point newPos = new Point(currentPos.x, currentPos.y + 1);

        // Checks if the active tetronimo collides, will create a new one if so
        if (gameFieldModel.tetronimoCollides(positions, 0, 1)) {
            gameFieldModel.checkForLines();
            gameFieldModel.checkGameOver();
            gameFieldModel.createNewTetronimo();
            return;
        }

        // Sets the actual new Position
        gameFieldModel.getActiveTetronimo().setPosition(newPos);

        // Applies the changes on the fieldData array
        gameFieldModel.removeTetronimoFromGameField(positions, currentPos);
        gameFieldModel.placeTetronimoOnGameField(positions, newPos);
    }

    public void stopTimer() {
        if (timer != null && timer.isRunning()) {
            timer.stop();
        }
    }

    public void calculateFallTime(int level) {
        int newFallTime = DEFAULT_FALL_TIME;

        for (int i = 0; i < level; i++) {
            if (i < 19) {
                newFallTime -= 50;
            }

            if (i >= 19 && newFallTime > 5) {
                newFallTime -= 5;
            }
        }

        if (softDropActive && newFallTime > SOFT_DROP_TIME) {
            newFallTime = SOFT_DROP_TIME;
        }

        fallTime = newFallTime;
        timer.setDelay(newFallTime);
    }

    //------------------------------- Getter and Setter -----------------------------//

    public boolean isSoftDropActive() {
        return softDropActive;
    }

    public void setSoftDropActive(boolean softDropActive) {
        this.softDropActive = softDropActive;
    }
}