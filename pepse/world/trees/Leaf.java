package pepse.world.trees;

import danogl.components.ScheduledTask;
import danogl.components.Transition;
import danogl.gui.rendering.RectangleRenderable;
import danogl.util.Vector2;
import pepse.util.ColorSupplier;
import pepse.world.Block;
import pepse.world.Observer;

import java.awt.*;
import java.util.Random;

/**
 * Represents a leaf object in the game that can move and change its dimensions over time.
 * The leaf has a color and performs animation transitions for its dimensions and angle.
 */
public class Leaf extends Block implements Observer {

    private static final Color LEAF_COLOR = new Color(50, 200, 30);
    private static final Vector2 TRANS_DIM_INIT_VALUE = new Vector2(Block.SIZE, Block.SIZE);
    private static final Vector2 TRANS_DIM_FINAL_VALUE = new Vector2(Block.SIZE, 1);
    private static final float TRANS_DIM_TIME = 1f;
    private static final float OBSERVE_ANGLE = 90f;
    private static final int OBSERVE_SPEED = 0;
    private static final float INIT_ANGLE = 30f;
    private static final float TRANS_ANGLE_TIME = 1f;
    private static final String LEAF_TAG = "leaf";
    private static final int MAX_SPEED = 5;

    /**
     * Constructs a Leaf object with a specified position.
     * The leaf is initialized with a color and a random animation delay.
     *
     * @param topLeftCorner The initial position of the leaf in window coordinates (pixels).
     */
    public Leaf(Vector2 topLeftCorner) {
        super(topLeftCorner,
                new RectangleRenderable(ColorSupplier.approximateColor(LEAF_COLOR)));
        Random random = new Random();

        float delay = random.nextFloat();
        int angleSpeed = random.nextInt(MAX_SPEED);
        int dimSpeed = random.nextInt(MAX_SPEED);


        setDelay(delay, () -> {
            transDim(dimSpeed);
            transAngle(angleSpeed,INIT_ANGLE);
        }
        );
    }

    /**
     * Gets the tag of this leaf.
     * This tag is used to identify the leaf object in the game.
     *
     * @return The tag of the leaf.
     */
    @Override
    public String getTag() {
        return LEAF_TAG;
    }

    /**
     * Starts a transition for the leaf's dimensions.
     * The transition interpolates the leaf's size from an initial value to a final value.
     *
     * @param speed The speed of the dimension transition.
     */
    private void transDim(int speed) {

        new Transition<>(
                this,
                this::setDimensions,
                TRANS_DIM_INIT_VALUE,
                TRANS_DIM_FINAL_VALUE,
                Transition.CUBIC_INTERPOLATOR_VECTOR,
                TRANS_DIM_TIME + speed,
                Transition.TransitionType.TRANSITION_BACK_AND_FORTH,
                null
        );
    }

    /**
     * Starts a transition for the leaf's angle.
     * The transition interpolates the leaf's angle from its current angle to a specified end angle.
     *
     * @param speed     The speed of the angle transition.
     * @param endAngle  The final angle for the transition.
     */
    private void transAngle(int speed, float endAngle) {
        new Transition<>(
                this,
                this.renderer()::setRenderableAngle,
                this.renderer().getRenderableAngle(),
                endAngle,
                Transition.LINEAR_INTERPOLATOR_FLOAT,
                TRANS_ANGLE_TIME + speed,
                Transition.TransitionType.TRANSITION_BACK_AND_FORTH,
                null
        );
    }

    /**
     * Sets a delay for a specified action to be executed.
     *
     * @param delay The delay time before the action is executed.
     * @param action The action to be executed after the delay.
     */
    private void setDelay(float delay, Runnable action) {
        new ScheduledTask(
                this,
                delay,
                false,
                action
        );
    }

    /**
     * Updates the leaf's angle based on its current angle and a predefined observe angle.
     * This method is called every frame to update the leaf's appearance.
     */
    @Override
    public void update() {
            transAngle(OBSERVE_SPEED,
                    OBSERVE_ANGLE+this.renderer().getRenderableAngle());
    }
}


