import Buildings.Building;
import Buildings.Tree;
import Tiles.*;

import java.util.Random;

public class GenerateWorld {
    public static int x = 1000;
    public static int y = 1000;
    public static int px = 0;
    public static int py = 0;
    public static double tile = 0;
    public static double tree = 0;


    public static long random = new Random().nextLong();
    public static long seed = random;
    public static double ground_schale = 0.05;
    public static double tree_schale = 0.03;
    public static Random rng = new Random(seed);


    public static Tile[][] ground = new Tile[y][x];
    public static Building[][] buildings = new Building[y][x];

    public void generate() {
        while (px != x) {
            while (py != y) {
                tile = OpenSimplex2.noise2(seed, px* ground_schale, py* ground_schale);
                tree = OpenSimplex2.noise2(seed*2, px * tree_schale, py * tree_schale);
                ground[py][px] = new GrassTile();
                if (tile < -0.10) ground[py][px] = new WaterTile();
                if (tile > -0.10 && tile < 0) ground[py][px] = new SandTile();

                if (tile >= 0) {
                    ground[py][px] = new GrassTile();
                    if (tree > 0.4 && rng.nextDouble() < 0.7) buildings[py][px] = new Tree();
                }

                py++;
            }
            px++;
            py = 0;
        }
    }
}