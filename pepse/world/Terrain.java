package pepse.world;

import danogl.gui.rendering.RectangleRenderable;
import danogl.gui.rendering.Renderable;
import danogl.util.Vector2;
import pepse.util.ColorSupplier;
import pepse.util.NoiseGenerator;

import java.awt.*;
import java.util.ArrayList;
import java.util.List;

/**
 * Represents the terrain in the game world.
 * Generates and manages blocks of terrain based on noise generation.
 */
public class Terrain {

    private static final int TERRAIN_DEPTH = 20;
    private static final float PART_OF_SCREEN = (2 /3.0f);
    private static final int NOISE_FACTOR = Block.SIZE*6;
    private static final Color BASE_GROUND_COLOR = new Color(212, 123, 74);
    private final NoiseGenerator noiseGenerator;
    float groundHeightAtX0;

    /**
     * Constructs a Terrain object.
     *
     * @param windowDimensions The dimensions of the game window.
     * @param seed             The seed for the noise generator.
     */
    public Terrain(Vector2 windowDimensions, int seed) {
        this.groundHeightAtX0 =  windowDimensions.y() * PART_OF_SCREEN;
        this.noiseGenerator = new NoiseGenerator(seed,(int)groundHeightAtX0);
    }

    /**
     * Returns the ground height at a specific x-coordinate using noise generation.
     *
     * @param x The x-coordinate.
     * @return The calculated ground height at that x-coordinate.
     */
    public float groundHeightAt(float x) {
            return groundHeightAtX0
                    + (float) noiseGenerator.noise(x, NOISE_FACTOR) ;
        }

    /**
     * Creates a list of terrain blocks within the specified x-coordinate range.
     *
     * @param minX The minimum x-coordinate.
     * @param maxX The maximum x-coordinate.
     * @return A list of Block objects representing terrain blocks.
     */
    public List<Block> createInRange(float minX, float maxX) {

        int xMin = (int) (minX -(minX % Block.SIZE));
        int xMax = (int) (maxX -(maxX % Block.SIZE));;
        List<Block> blocksList = new ArrayList<>();

        for (int x = xMin; x <= xMax; x += Block.SIZE) {
            float y = (int) (groundHeightAt(x) -(groundHeightAt(x) % Block.SIZE));
            for (int z = 0; z <= Terrain.TERRAIN_DEPTH; z++) {
                Renderable renderable =
                        new RectangleRenderable(ColorSupplier.approximateColor(BASE_GROUND_COLOR));
                Block block = new Block(new Vector2(x, y+(z*Block.SIZE)),
                        renderable);
                blocksList.add(block);
            }
        }
        return blocksList;
    }
}


