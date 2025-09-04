package pepse.world.trees;

import danogl.GameObject;
import danogl.components.GameObjectPhysics;
import danogl.gui.rendering.RectangleRenderable;
import danogl.gui.rendering.Renderable;
import danogl.util.Vector2;
import pepse.util.ColorSupplier;
import pepse.world.*;

import java.awt.*;
import java.nio.Buffer;
import java.util.Random;

/**
 * Represents the trunk of a tree in the game.
 * The trunk is a vertical segment with a specified width and height.
 * It can be created with a given color and has physical properties that prevent it from being moved.
 */
public class Trunk extends GameObject implements Observer {

    /**
     * The width of the tree trunk, equal to the size of a block.
     */
    public static final float TREE_WEIGHT = Block.SIZE;
    /**
     * The initial color of the tree trunk.
     */
    private static final Color TRUNK_INIT_COLOR = new Color(100,50,20);
    /**
     * The tag used to identify the tree trunk.
     */
    private static final String TRUNK_TAG = "trunk";
    /**
     * The color variation range for the tree trunk.
     */
    private static final int COLOUR_DELTA = 20;
    /**
     * The buffer value used in trunk height calculations.
     */
    private static final int BUFFER = 7;

    /**
     * Constructs a new Trunk instance with the specified position, dimensions, and renderable.
     *
     * @param topLeftCorner The position of the trunk in window coordinates (pixels).
     *                      (0,0) is the top-left corner of the window.
     * @param dimensions    The width and height of the trunk in window coordinates.
     * @param renderable    The renderable object representing the trunk's appearance. Can be null.
     */
    public Trunk(Vector2 topLeftCorner, Vector2 dimensions, Renderable renderable) {
        super(topLeftCorner, dimensions, renderable);
    }

    /**
     * Creates a new Trunk object with specified parameters for position, maximum height,
     * ground height, number of leaves per side, and a random generator for height variation.
     *
     * @param position The position of the trunk's base in the game world.
     * @param maxHeight The maximum height the trunk can reach.
     * @param groungHeight The height of the ground where the trunk is placed.
     * @param leave_per_side The number of leaves per side of the trunk.
     * @param random Random generator for generating height variations.
     * @return A new Trunk object with the given specifications.
     */
    public static Trunk create(int position, int maxHeight,float groungHeight, int leave_per_side,
                               Random random) {

        leave_per_side++;
        int height = random.nextInt(maxHeight);
        int calc_height = height+leave_per_side*Block.SIZE;
        Vector2 trunkDim = new Vector2(TREE_WEIGHT,calc_height);
        Trunk trunk =  new Trunk(Vector2.ZERO, trunkDim,
                new RectangleRenderable(TRUNK_INIT_COLOR));
        trunk.setTopLeftCorner(new Vector2(position, groungHeight-calc_height));
        trunk.setTag(TRUNK_TAG);
        trunk.physics().preventIntersectionsFromDirection(Vector2.ZERO);
        trunk.physics().setMass(GameObjectPhysics.IMMOVABLE_MASS);
        return trunk;
    }

    /**
     * Updates the trunk's renderable color to a slightly varied color from the initial color.
     * This is called each frame to simulate some visual change.
     */
    @Override
    public void update() {
        this.renderer().setRenderable(
                new RectangleRenderable
                        (ColorSupplier.approximateColor(TRUNK_INIT_COLOR,COLOUR_DELTA)));
    }

}
