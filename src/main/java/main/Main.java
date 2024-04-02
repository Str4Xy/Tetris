package main;

import util.Controller;

import javax.swing.*;
import javax.swing.plaf.metal.DefaultMetalTheme;
import javax.swing.plaf.metal.MetalLookAndFeel;

public class Main {

    public static void main(String[] args) {
        Controller controller = new Controller();
        controller.startGUI();
    }
}