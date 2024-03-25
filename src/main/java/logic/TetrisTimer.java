package logic;

import util.Constants;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;

public class TetrisTimer extends SwingWorker<Void, Void> {

    private final GameFieldModel gameFieldModel;

    public TetrisTimer(GameFieldModel gameFieldModel) {
        this.gameFieldModel = gameFieldModel;
    }

    @Override
    protected Void doInBackground() {
        Timer timer = new Timer(Constants.TETRIS_TIMER, new ActionListener() {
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
        // DEBUG:
        System.out.println(gameFieldModel.getActiveTetronimo().getPosition());
        System.out.println("Sending field Data!");

        gameFieldModel.sendFieldData();
    }

    private void moveTetronimoOnFieldData() {
        ArrayList<Point> positions = gameFieldModel.getActiveTetronimo().getTetrominoType().getCoordinates();
        Point currentPos = gameFieldModel.getActiveTetronimo().getPosition();
        Point newPos = new Point(currentPos.x, currentPos.y + 1);

        // Checks if the active tetronimo collides, will create a new one if so
        if (gameFieldModel.tetronimoCollides(positions, 0, 1)) {
            gameFieldModel.createNewTetronimo();
            return;
        }

        // Sets the actual new Position
        gameFieldModel.getActiveTetronimo().setPosition(newPos);

        // Applies the changes on the fieldData array
        gameFieldModel.removeTetronimoFromGameField(positions, currentPos);
        gameFieldModel.placeTetronimoOnGameField(positions, newPos);
    }
}