package pepse.world.trees;


import pepse.world.Block;
import pepse.world.Terrain;

import java.util.*;

/**
 * Manages the creation of flora (trees) in the game world.
 * Responsible for generating trees within a specified range based on terrain and window parameters.
 */
public class Flora {

    private static final int TILT = 10;
    private static final float HEIGHT_BUFFER = 2.5f;
    private static final float SET_HIEGHT = 0.5f;
    private static final int ODDS = 0;

    private final Terrain terrain;
    private final float windowHeight;
    private final float avatarHeight;
    private final int seed;
    private final int cycle;

    /**
     * Constructs a Flora object for managing tree generation.
     *
     * @param terrain        The terrain object used for ground height calculations.
     * @param windowHeight   The height of the game window.
     * @param avatarHeight   The height of the avatar.
     * @param seed           The seed for random number generation.
     * @param cycle          The cycle duration for tree growth or behavior.
     */
    public Flora(Terrain terrain, float windowHeight,
                 float avatarHeight, int seed, int cycle) {
        this.terrain = terrain;
        this.windowHeight = windowHeight;
        this.avatarHeight = avatarHeight;
        this.seed = seed;
        this.cycle = cycle;
    }

    /**
     * Creates a list of trees within a specified x-coordinate range.
     * The trees are randomly generated based on terrain and window parameters.
     *
     * @param minX The minimum x-coordinate for the range.
     * @param maxX The maximum x-coordinate for the range.
     * @return A list of trees created within the specified range.
     */
    public List<Tree> createInRange(float minX, float maxX) {
        List<Tree> trees = new ArrayList<Tree>();

        int xMin = (int) (minX - (minX % Block.SIZE));
        int xMax = (int) (maxX - (maxX % Block.SIZE));

        for (int x = xMin; x < xMax; x += Block.SIZE) {

            float groundHeightY = this.terrain.groundHeightAt(x);
            float maxHeight =
                    groundHeightY* SET_HIEGHT - (this.avatarHeight * HEIGHT_BUFFER);
            Random random = new Random(Objects.hash(x,seed));
            if (random.nextInt(TILT) == ODDS) {
                Tree tree = Tree.create(x,(int) maxHeight,groundHeightY,random,cycle);
                trees.add(tree);
            }
        }
        return trees;
    }
}
