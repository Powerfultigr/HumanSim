package Tiles;

import java.awt.*;

public class GrassTile extends Tile {
    @Override
    public void draw(Graphics g, int x, int y, int size) {
        g.setColor(new Color(110, 170, 90));
        g.fillRect(x,y ,size,size);
    }
}
