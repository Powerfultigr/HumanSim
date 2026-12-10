import Buildings.Building;
import Tiles.Tile;

import javax.swing.*;
import java.awt.event.ActionEvent;

public class Main {


    public static Tile[][] ground = {};
    public static Building[][] buildings = {};



    public static void main(String[] args) {

        GenerateWorld genworld = new GenerateWorld();

        genworld.generate();
        ground = GenerateWorld.ground;
        buildings = GenerateWorld.buildings;
            SwingUtilities.invokeLater(() -> {

                JFrame frame = new JFrame("Human Simulation");

                frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

                Render render = new Render();

                frame.add(render);
                frame.pack();

                frame.setLocationRelativeTo(null);
                frame.setVisible(true);

            });

    }
}