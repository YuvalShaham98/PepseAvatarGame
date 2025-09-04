package pepse.world.daynight;

import danogl.GameObject;
import danogl.components.CoordinateSpace;
import danogl.components.Transition;
import danogl.gui.WindowController;
import danogl.gui.rendering.OvalRenderable;
import danogl.util.Vector2;

import java.awt.*;

/**
 * A utility class for creating a sun object in the game world.
 * The class provides a static method to create a sun object that
 * transitions in a circular path to simulate the sun's movement.
 *
 */
public class Sun {

    private static final float MIDDLE = (1/2f);
    private static final float Y_PLACE = 50;
    private static final Vector2 SUN_SIZE =new Vector2(60,60);
    private static final float INIT_ANGLE =0;
    private static final float BUFFER = 50f;
    private static final float FINAL_ANGLE = 360f;
    private static final String SUN_TAG = "sun";

    /**
     * Creates a sun object that moves in a circular path in the game world.
     * The sun object is represented by a yellow oval and simulates the sun's movement.
     *
     * @param windowDimensions The dimensions of the game window.
     * @param cycleLength The duration of one complete cycle of the sun's movement.
     * @return The created sun GameObject.
     */
    public static GameObject create(Vector2 windowDimensions, float cycleLength){
                Vector2 initialSunCenter = new Vector2(windowDimensions.x()*MIDDLE ,Y_PLACE );
        GameObject sun = new GameObject(initialSunCenter, SUN_SIZE, new OvalRenderable(Color.YELLOW));
        sun.setCoordinateSpace(CoordinateSpace.CAMERA_COORDINATES);
        Vector2 cycleCenter = new Vector2(windowDimensions.x()*MIDDLE, windowDimensions.y()*MIDDLE);

        new Transition<Float>(
                sun,
                (Float angle) -> {
                    sun.setCenter(initialSunCenter.subtract(cycleCenter).rotated
                            (angle).add(cycleCenter));
                },
                FINAL_ANGLE,
                INIT_ANGLE,
                Transition.LINEAR_INTERPOLATOR_FLOAT,
                cycleLength,
                Transition.TransitionType.TRANSITION_LOOP,
                null
        );
        sun.setTag(SUN_TAG);
        return sun;
    }
}
