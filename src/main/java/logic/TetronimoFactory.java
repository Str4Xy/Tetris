package logic;

import enums.TetronimoType;
import gui.Components.Tetronimo;
import util.Constants;

import java.awt.*;
import java.util.ArrayList;
import java.util.Collections;

public class TetronimoFactory {

    private static final ArrayList<Tetronimo> bag = new ArrayList<>();

    private TetronimoFactory() {
        // No Instantiation
    }

    public static Tetronimo createRandomTetronimo() {
        if (bag.isEmpty()) {
            fillBag();
        }
        return bag.removeFirst();
    }

    private static void fillBag() {
        TetronimoType[] types = TetronimoType.values();

        for (TetronimoType type : types) {
            bag.add(new Tetronimo(type));
            bag.add(new Tetronimo(type));
        }

        Collections.shuffle(bag);
    }
}
