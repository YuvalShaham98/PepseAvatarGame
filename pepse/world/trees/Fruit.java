package pepse.world.trees;

import danogl.GameObject;
import danogl.collisions.Collision;
import danogl.components.ScheduledTask;
import danogl.gui.rendering.OvalRenderable;

import danogl.util.Vector2;
import pepse.util.ColorSupplier;
import pepse.world.Avatar;
import pepse.world.Block;
import pepse.world.Observer;

import java.awt.*;
import java.util.Random;

/**
 * Represents a fruit object that can be collected by the avatar.
 * The fruit has a color that changes randomly over time and provides energy to the avatar when collected.
 */
public class Fruit extends GameObject implements Observer  {

    private static final int MAX_COLOUR = 255;
    private static final int FRUIT_ENERGY =10;
    private static final Vector2 FRUIT_DIM = Vector2.ONES.mult(Block.SIZE*0.7f);
    private static final Color FRUIT_COLOR = new Color(136, 18, 211);


    private final int cycle;


    /**
     * Constructs a Fruit object with a specified position and cycle time.
     *
     * @param topLeftCorner The initial position of the fruit in window coordinates (pixels).
     * @param cycle         The duration in frames for the fruit's color change cycle.
     */
    public Fruit(Vector2 topLeftCorner, int cycle) {
        super(topLeftCorner, FRUIT_DIM,
                new OvalRenderable(ColorSupplier.approximateColor(FRUIT_COLOR)));
        this.cycle = cycle;
    }

    /**
     * Sets the delay for the fruit's appearance and initiates color change after a specified cycle.
     */
    private void setDelay() {
        this.setDimensions(Vector2.ZERO);

        new ScheduledTask(
                this,
                cycle,
                false,
                () ->
                    this.setDimensions(FRUIT_DIM));
    }

    /**
     * Determines whether this fruit should collide with another GameObject.
     * In this case, it should only collide with an Avatar.
     *
     * @param other The other GameObject to check for collision.
     * @return True if this fruit should collide with the specified GameObject; false otherwise.
     */
    @Override
    public boolean shouldCollideWith(GameObject other) {
        return other instanceof Avatar;
    }

    /**
     * Called when a collision with another GameObject occurs.
     * If the other object is an Avatar, the avatar's energy level is increased,
     * and the fruit's appearance is delayed.
     *
     * @param other     The other GameObject involved in the collision.
     * @param collision Information about the collision.
     */
    @Override
    public void onCollisionEnter(GameObject other, Collision collision) {
        this.setDelay();
        Avatar avatar = (Avatar) other;
        avatar.addToEnergyLevel(FRUIT_ENERGY);

    }

    /**
     * Updates the fruit's color to a random color.
     * This method is called every frame to ensure the fruit's color changes dynamically.
     */
    @Override
    public void update() {
        Random rand = new Random();
        int firstColor = rand.nextInt(MAX_COLOUR);
        int secondColor = rand.nextInt(MAX_COLOUR);
        int thirdColor = rand.nextInt(MAX_COLOUR);
        this.renderer().setRenderable( new OvalRenderable(ColorSupplier
                .approximateColor(new Color(firstColor,secondColor,thirdColor))));
    }
}

