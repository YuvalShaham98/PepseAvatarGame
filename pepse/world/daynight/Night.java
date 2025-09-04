package pepse.world.daynight;

import danogl.GameObject;
import danogl.components.CoordinateSpace;
import danogl.components.Transition;
import danogl.gui.rendering.RectangleRenderable;
import danogl.util.Vector2;

import java.awt.*;

/**
 * A utility class for creating a night-time effect in the game world.
 * The class provides a static method to create a night object that
 * transitions between night and day.
 *
 * @author Roy & Yuval
 */
public class Night {

    private static final String NIGHT_TAG = "night";
    private static final Float MIDNIGHT_OPACITY = 0.5f;
    private static final Float NOON_OPACITY = 0f;
    private static final float HALF = 0.5f;

    /**
     * Creates a night object that transitions between night and day.
     * The night object covers the entire window with a black rectangle,
     * changing its opacity to simulate day-night cycle.
     *
     * @param windowDimensions The dimensions of the game window.
     * @param cycle The duration of the day-night cycle in seconds.
     * @return The created night GameObject.
     */
    public static GameObject create(Vector2 windowDimensions, int cycle){

        cycle = (int) (cycle*HALF);
        GameObject night = new GameObject(Vector2.ZERO,windowDimensions, new
                RectangleRenderable(Color.BLACK));
        night.setCoordinateSpace(CoordinateSpace.CAMERA_COORDINATES);
        night.setTag(NIGHT_TAG);
        new Transition<Float>(night,night.renderer()::setOpaqueness,NOON_OPACITY,
                MIDNIGHT_OPACITY,Transition.CUBIC_INTERPOLATOR_FLOAT,cycle,
                Transition.TransitionType.TRANSITION_BACK_AND_FORTH,null);
        return night;
    }
}
