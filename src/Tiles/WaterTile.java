package Tiles;

import java.awt.*;

public class WaterTile extends Tile {
    @Override
    public void draw(Graphics g, int x, int y, int size) {
        Graphics2D g2 = (Graphics2D) g.create();

        // Verandert met de tijd, daardoor bewegen de golven
        int waveOffset = (int) ((System.currentTimeMillis() / 40) % size);

        float[] fractions = {0f, 0.5f, 1f};
        Color[] colors = {
                new Color(10, 75, 150),
                new Color(20, 110, 190),
                new Color(10, 75, 150)
        };

        g2.setPaint(new LinearGradientPaint(
                x + waveOffset, y,
                x + size + waveOffset, y,
                fractions, colors,
                MultipleGradientPaint.CycleMethod.REPEAT
        ));
        g2.fillRect(x, y, size, size);
        g2.dispose();
    }
}