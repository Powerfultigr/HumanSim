package Tiles;

import java.awt.*;

public class SandTile extends Tile {
    @Override
    public void draw(Graphics g, int x, int y, int size) {
        g.setColor(new Color(220, 187, 80));
        g.fillRect(x,y ,size,size);
    }
}
