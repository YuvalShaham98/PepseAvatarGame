package pepse.world.daynight;

import danogl.GameObject;
import danogl.components.CoordinateSpace;
import danogl.gui.rendering.OvalRenderable;
import java.awt.*;

/**
 * A utility class for creating a sun halo effect in the game world.
 * The class provides a static method to create a sun halo object that
 * surrounds the sun with a translucent yellow glow.
 *
 */
public class SunHalo {

    private static final float BIGGER = 1.5f;
    private static final Color HALO_COLOR = new Color(255,255,0,20);
    private static final String HALO_TAG ="halo";

    /**
     * Creates a sun halo object that surrounds the sun with a translucent yellow glow.
     * The halo is positioned at the same location as the sun and is larger in size.
     *
     * @param sun The sun GameObject around which the halo will be created.
     * @return The created sun halo GameObject.
     */
    public static GameObject create(GameObject sun){

        GameObject sunHalo = new GameObject(sun.getTopLeftCorner(),
                sun.getDimensions().mult(BIGGER),
                new OvalRenderable(HALO_COLOR));
        sunHalo.setCoordinateSpace(CoordinateSpace.CAMERA_COORDINATES);
        sunHalo.setTag(HALO_TAG);
        return sunHalo;
    }
}
