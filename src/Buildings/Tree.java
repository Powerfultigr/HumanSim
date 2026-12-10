package Buildings;

import javax.imageio.ImageIO;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;

public class Tree extends Building {
    private static BufferedImage texture;

    static {
        try {
            texture = ImageIO.read(new File("src/Textures/tree.png"));
        } catch (IOException e) {
            System.out.println("Kon tree.png niet laden");
        }
    }

    public void draw(Graphics g, int x, int y, int size) {
        if (texture != null) {
            g.drawImage(texture, x, y, size, size, null);
        }
    }
}