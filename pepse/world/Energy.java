package pepse.world;

import danogl.GameObject;
import danogl.components.CoordinateSpace;
import danogl.gui.rendering.TextRenderable;
import danogl.util.Vector2;

/**
 * Represents the energy display for the avatar in the game.
 * This display shows the current energy level of the avatar as a percentage.
 *
 */
public class Energy extends GameObject {

    private static final Vector2 DIMENTION = new Vector2(64, 64);
    private static final String END_OF_MESSAGE = "%";
    private final TextRenderable text;
    private final Avatar avatar;

    /**
     * Constructs an Energy object.
     *
     * @param topLeftCorner The top-left corner position of the energy display.
     * @param textRenderable The renderable text used to display the energy level.
     * @param avatar The avatar whose energy level is being displayed.
     */
    public Energy(Vector2 topLeftCorner,TextRenderable textRenderable, Avatar avatar) {
        super(topLeftCorner, DIMENTION, textRenderable);
        this.avatar = avatar;
        text = textRenderable;
        this.setCoordinateSpace(CoordinateSpace.CAMERA_COORDINATES);
    }

    /**
     * Updates the energy display. This method is called once per frame.
     *
     * @param deltaTime The time that has passed since the last frame (in seconds).
     */
    @Override
    public void update(float deltaTime) {
        super.update(deltaTime);
        this.setCoordinateSpace(CoordinateSpace.CAMERA_COORDINATES);
        this.text.setString(this.avatar.getEnergyLevel() + END_OF_MESSAGE);
    }
}
