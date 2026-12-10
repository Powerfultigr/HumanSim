package Tiles;

import java.awt.*;

public class StoneTile extends Tile {
    @Override
    public void draw(Graphics g, int x, int y, int size) {
        g.setColor(new Color(88, 90, 85));
        g.fillRect(x,y ,size,size);
    }
}
