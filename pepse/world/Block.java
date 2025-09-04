package pepse.world;
import danogl.GameObject;
import danogl.components.CoordinateSpace;
import danogl.components.GameObjectPhysics;
import danogl.components.Transition;
import danogl.gui.ImageReader;
import danogl.gui.rendering.RectangleRenderable;
import danogl.gui.rendering.Renderable;
import danogl.util.Vector2;

/**
 * Represents a block in the game world.
 * Blocks are immovable objects that can be used to construct terrain and other structures.
 *
 */
public class Block extends GameObject {

    /**
     * block size
     */
    public static final int SIZE = 30;

    /**
     * Constructs a Block object.
     *
     * @param topLeftCorner The top-left corner position of the block.
     * @param renderable The renderable to display for the block.
     */
    public Block(Vector2 topLeftCorner, Renderable renderable) {

        super(topLeftCorner, Vector2.ONES.mult(SIZE), renderable);
        physics().preventIntersectionsFromDirection(Vector2.ZERO);
        physics().setMass(GameObjectPhysics.IMMOVABLE_MASS);
    }

}
