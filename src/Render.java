import Buildings.Building;
import Buildings.Tree;
import Tiles.Tile;

import javax.swing.*;
import java.awt.*;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.util.HashSet;
import java.util.Set;

public class Render extends JPanel {
    Tile[][] ground = Main.ground;
    Building[][] buildings = Main.buildings;
    private Tree tree = new Tree();
    public static int tileSize = 50;
    double cameraY = 0; // in pixels
    double cameraX = 0; // in pixels
    int speed = 6;

    // Alle toetsen die nu ingedrukt zijn
    Set<Integer> keys = new HashSet<>();

    public Render() {
        setPreferredSize(new Dimension(800, 600));
        setupControls();

        Timer timer = new Timer(16, e -> {
            update();
            repaint();
        });
        timer.start();
    }

    public void setupControls() {
        setFocusable(true);

        addKeyListener(new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent e) {
                keys.add(e.getKeyCode());
            }

            @Override
            public void keyReleased(KeyEvent e) {
                keys.remove(e.getKeyCode());
            }
        });
    }

    // Wordt ongeveer 60 keer per seconde uitgevoerd
    private void update() {
        // Bewegen

        if (keys.contains(KeyEvent.VK_MINUS) || keys.contains(KeyEvent.VK_SUBTRACT)) {
            speed -= 1;
        }
        if (keys.contains(KeyEvent.VK_EQUALS) || keys.contains(KeyEvent.VK_PLUS)
                || keys.contains(KeyEvent.VK_ADD)) {
            speed += 1;
        }
        if (keys.contains(KeyEvent.VK_W)) cameraY -= speed;
        if (keys.contains(KeyEvent.VK_S)) cameraY += speed;
        if (keys.contains(KeyEvent.VK_A)) cameraX -= speed;
        if (keys.contains(KeyEvent.VK_D)) cameraX += speed;

        // Zoomen
        if (keys.contains(KeyEvent.VK_SPACE)) zoom(tileSize - 1);
        if (keys.contains(KeyEvent.VK_SHIFT)) zoom(tileSize + 1);
        if (keys.contains(KeyEvent.VK_Z)) zoom(50);
        if (keys.contains(KeyEvent.VK_Z)) speed = 6;

        // Niet buiten de map
        double maxX = ground[0].length * tileSize - getWidth();
        double maxY = ground.length * tileSize - getHeight();
        cameraX = Math.max(0, Math.min(cameraX, maxX));
        cameraY = Math.max(0, Math.min(cameraY, maxY));
    }

    private void zoom(int newSize) {
        newSize = Math.max(10, Math.min(newSize, 150));

        // Zorg dat het midden van het scherm op zijn plek blijft
        double factor = (double) newSize / tileSize;
        cameraX = (cameraX + getWidth() / 2.0) * factor - getWidth() / 2.0;
        cameraY = (cameraY + getHeight() / 2.0) * factor - getHeight() / 2.0;

        tileSize = newSize;
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        int camX = (int) cameraX;
        int camY = (int) cameraY;

        // Grond: teken alleen wat je ziet
        for (int y = camY / tileSize; y < ground.length && y * tileSize - camY < getHeight(); y++) {
            for (int x = camX / tileSize; x < ground[y].length && x * tileSize - camX < getWidth(); x++) {
                int screenX = x * tileSize - camX;
                int screenY = y * tileSize - camY;

                ground[y][x].draw(g, screenX, screenY, tileSize);

                // Rasterlijnen
                g.setColor(new Color(0, 0, 0, 50));
                g.drawRect(screenX, screenY, tileSize, tileSize);
            }
        }

        // Gebouwen
        for (int y = camY / tileSize; y < ground.length && y * tileSize - camY < getHeight(); y++) {
            for (int x = camX / tileSize; x < ground[y].length && x * tileSize - camX < getWidth(); x++) {
                int screenX = x * tileSize - camX;
                int screenY = y * tileSize - camY;

                if (buildings[y][x] != null) {
                    buildings[y][x].draw(g, screenX, screenY, tileSize);
                    System.out.println(buildings[y][x].toString());
                }

            }
        }
    }

    private void drawBuilding(Graphics g, int building, int screenX, int screenY) {
        tree.draw(g, screenX, screenY, tileSize);
    }
}