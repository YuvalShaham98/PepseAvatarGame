package pepse.world;

import danogl.GameObject;

import danogl.collisions.Collision;
import danogl.gui.ImageReader;
import danogl.gui.UserInputListener;
import danogl.gui.rendering.*;
import danogl.util.Vector2;
import java.awt.event.KeyEvent;
import java.util.ArrayList;
import java.util.List;


/**
 * Represents the player-controlled avatar in the game.
 * The avatar can run, jump, and has energy levels that deplete with actions.
 * Implements the Subject interface to notify observers on specific events.
 *
 */
public class Avatar extends GameObject implements Subject {

    private static final float VELOCITY_X = 400;
    private static final float VELOCITY_Y = -650;
    private static final float GRAVITY = 600;
    private static final int AVATAR_SIZE = 50;
    private static final int MAX_LIFE = 100;
    private static final float RUN_ENERGY = 0.5f;
    private static final float JUMP_ENERGY = 10;
    private static final float GROUND_LEVEL = 0;
    private static final String OBJECT_NAME = "avatar";
    private static final String EMPTY_STRING = "";
    private static final String INIT_IMG= "assets/idle_0.png";
    private static final String[] STATIC_IMG=
            {"assets/idle_0.png", "assets/idle_1.png","assets/idle_2.png","assets/idle_3.png"};
    private static final String[] JUMP_IMG=
            {"assets/jump_0.png", "assets/jump_1.png","assets/jump_2.png","assets/jump_3.png"};
    private static final String[] RUN_IMG=
            {"assets/run_0.png", "assets/run_1.png","assets/run_2.png","assets/run_3.png"};

    private static final double TIME_BETWEEN_FRAMES = 0.5;

    private final UserInputListener inputListener;
    private float energyLevel;
    private AnimationRenderable staticAnimation;
    private AnimationRenderable runAnimation;
    private AnimationRenderable jumpAnimation;
    private final ImageReader imageReader;
    private final List<Observer> observerList = new ArrayList<>();

    /**
     * Constructs an Avatar object.
     *
     * @param topLeftCorner The initial position of the avatar.
     * @param inputListener The listener for user input.
     * @param imageReader The reader to load images.
     */
    public Avatar(Vector2 topLeftCorner, UserInputListener inputListener,
                  ImageReader imageReader){

        super(topLeftCorner, Vector2.ONES.mult(AVATAR_SIZE),
                imageReader.readImage(INIT_IMG,true));
        physics().preventIntersectionsFromDirection(Vector2.ZERO);
        transform().setAccelerationY(GRAVITY);
        this.inputListener = inputListener;
        this.energyLevel = MAX_LIFE;
        this.imageReader = imageReader;
        createAnimations();

    }

    /**
     * Initializes the animations for the avatar.
     */
    private void createAnimations(){
        this.staticAnimation =
                new AnimationRenderable(createRenderableArray(STATIC_IMG), TIME_BETWEEN_FRAMES);
        this.jumpAnimation =
                new AnimationRenderable(createRenderableArray(JUMP_IMG), TIME_BETWEEN_FRAMES);
        this.runAnimation =
                new AnimationRenderable(createRenderableArray(RUN_IMG), TIME_BETWEEN_FRAMES);
    }

    @Override
    public String getTag() {
        return OBJECT_NAME;
    }

    /**
     * Gets the current energy level of the avatar.
     *
     * @return The energy level.
     */
    public int getEnergyLevel() {
        return (int) energyLevel;
    }

    /**
     * Creates an array of ImageRenderable objects from an array of image file paths.
     *
     * @param stringArr The array of image file paths.
     * @return The array of ImageRenderable objects.
     */
    private ImageRenderable[] createRenderableArray(String[] stringArr) {
        ImageRenderable[] rendererArray = new ImageRenderable[stringArr.length];
        for (int i = 0; i < stringArr.length; i++) {
            rendererArray[i] = imageReader.readImage(stringArr[i],true);
        }
        return rendererArray;
    }

    /**
     * Adds a specified amount to the avatar's energy level.
     * The energy level is capped at MAX_LIFE.
     *
     * @param amount The amount of energy to add.
     */
    public void addToEnergyLevel(float amount) {
        if(energyLevel+amount > MAX_LIFE){
            energyLevel = MAX_LIFE;
            return;
        }

        energyLevel += amount;
    }



    /**
     * Updates the state of the avatar. Handles movement, jumping, and energy depletion.
     * Notifies observers when the avatar jumps.
     *
     * @param deltaTime The time that has passed since the last update.
     */
    @Override
    public void update(float deltaTime) {
        super.update(deltaTime);
        float xVel = 0;
        boolean rest = true;

        if(this.energyLevel > RUN_ENERGY){
            if(inputListener.isKeyPressed(KeyEvent.VK_LEFT)){
                xVel -= VELOCITY_X;
                this.renderer().setRenderable(this.runAnimation);
                this.renderer().setIsFlippedHorizontally(true);
            }

            if(inputListener.isKeyPressed(KeyEvent.VK_RIGHT)){
                xVel += VELOCITY_X;
                this.renderer().setRenderable(this.runAnimation);
                this.renderer().setIsFlippedHorizontally(false);
            }


            transform().setVelocityX(xVel);
        }
        if (xVel != 0){
            this.energyLevel -= RUN_ENERGY;
            rest = false;
        }

        if(inputListener.isKeyPressed(KeyEvent.VK_SPACE) && getVelocity().y() == GROUND_LEVEL
                && this.energyLevel > JUMP_ENERGY) {
            this.notifyObservers();
            this.energyLevel -= JUMP_ENERGY;
            transform().setVelocityY(VELOCITY_Y);
            this.renderer().setRenderable(this.jumpAnimation);
            rest = false;

        }
        if (rest && this.energyLevel< MAX_LIFE &&  getVelocity().y() == GROUND_LEVEL){
            this.renderer().setRenderable(this.staticAnimation);
            this.energyLevel ++;
        }

    }

    /**
     * Gets the height of the avatar.
     *
     * @return The height of the avatar.
     */
    public int getAvatarHeight(){

        return AVATAR_SIZE;
    }

    /**
     * Attaches an observer to the avatar.
     *
     * @param observer The observer to attach.
     */
    @Override
    public void attach(Observer observer) {
        observerList.add(observer);
    }

    /**
     * Removes an observer from the avatar.
     *
     * @param observer The observer to remove.
     */
    @Override
    public void remove(Observer observer) {
        observerList.remove(observer);
    }

    /**
     * Notifies all attached observers of an event.
     */
    @Override
    public void notifyObservers() {
        for(Observer observer : observerList){
            observer.update();
        }

    }
}


