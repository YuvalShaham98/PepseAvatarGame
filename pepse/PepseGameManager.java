package pepse;

import danogl.GameManager;
import danogl.GameObject;
import danogl.collisions.Layer;
import danogl.components.Transition;
import danogl.gui.ImageReader;
import danogl.gui.SoundReader;
import danogl.gui.UserInputListener;
import danogl.gui.WindowController;
import danogl.gui.rendering.Camera;
import danogl.gui.rendering.TextRenderable;
import danogl.util.Vector2;
import pepse.world.*;
import pepse.world.daynight.Night;
import pepse.world.daynight.Sun;
import pepse.world.daynight.SunHalo;
import pepse.world.trees.*;
import java.util.List;

/**
 * Manages the game elements and mechanics specific to the Pepse game.
 * Extends GameManager for game management functionalities.
 */
public class PepseGameManager extends GameManager {

    private static final int SCREEN_BLOCK = 750  ;
    private static final int SEED = 1;
    private static final int CYCLE = 30;
    private static final float HALF = 0.5f;
    private static final Vector2 ENERGY_PLACE = new Vector2(30,30);
    private static final String EMPTY_STR = "";
    private static final float TOP_SKY =0;
    private static final int NEXT_LAYER =1;

    private Vector2 initialAvatarLocation;
    private Avatar avatar;
    private Terrain terrain;
    private Flora flora;
    private int minX;
    private int maxX;
    private UserInputListener inputListener;
    private ImageReader imageReader;
    private WindowController windowController;

    /**
     * Initializes the game with required resources and initial setup.
     *
     * @param imageReader     The reader for game images.
     * @param soundReader     The reader for game sounds.
     * @param inputListener   The listener for user input.
     * @param windowController The controller for the game window.
     */
    @Override
    public void initializeGame(ImageReader imageReader, SoundReader soundReader, UserInputListener
            inputListener, WindowController windowController) {

        super.initializeGame(imageReader, soundReader, inputListener, windowController);
        this.windowController = windowController;
        this.imageReader = imageReader;
        this.inputListener = inputListener;

        minX = 0;
        maxX = (int)(windowController.getWindowDimensions().x());

        createDayNight();

        this.terrain =  new Terrain(windowController.getWindowDimensions(), SEED);

        createTerrain(minX - SCREEN_BLOCK, maxX + SCREEN_BLOCK);

        createAvatar();

        creatEnergySign();

        float windowHeight = windowController.getWindowDimensions().y();
        this.flora = new Flora(terrain,windowHeight, avatar.getAvatarHeight(), SEED,CYCLE);
        createFlora(minX - SCREEN_BLOCK, maxX + SCREEN_BLOCK);

        this.createCamera();
    }

    /**
     * Creates terrain blocks within the specified x-coordinate range.
     *
     * @param xMin The minimum x-coordinate.
     * @param xMax The maximum x-coordinate.
     */
    private void createTerrain(float xMin, float xMax){

        List<Block> blocksList = terrain.createInRange(xMin,xMax);

        for (Block b : blocksList) {
            gameObjects().addGameObject(b, Layer.STATIC_OBJECTS);
        }


    }

    /**
     * Creates the avatar at the center of the screen.
     */
    private void createAvatar(){
        float middleOfSkyX = windowController.getWindowDimensions().x()*HALF;
        initialAvatarLocation = new Vector2(middleOfSkyX,terrain.groundHeightAt(middleOfSkyX)-Block.SIZE);
    this.avatar = new Avatar(initialAvatarLocation, inputListener, imageReader);
        gameObjects().addGameObject(avatar, Layer.DEFAULT);
    }

    /**
     * Creates the energy sign at a specific location on the screen.
     */
    private void creatEnergySign(){
        Energy energy = new Energy(ENERGY_PLACE,new TextRenderable(EMPTY_STR), avatar);
        gameObjects().addGameObject(energy, Layer.UI);

    }

    /**
     * Creates flora elements within the specified x-coordinate range.
     *
     * @param xMin The minimum x-coordinate.
     * @param xMax The maximum x-coordinate.
     */
    private void createFlora(float xMin, float xMax){

        List<Tree> trees = flora.createInRange(xMin, xMax);
        for(Tree tree : trees) {
            avatar.attach(tree.getTrunk());
            gameObjects().addGameObject(tree.getTrunk(), Layer.STATIC_OBJECTS);
            gameObjects().addGameObject(tree.getTrunk(), Layer.STATIC_OBJECTS);
            for (Leaf leaf : tree.getLeaves()) {
                gameObjects().addGameObject(leaf, Layer.FOREGROUND);
                avatar.attach(leaf);
            }
            for (Fruit fruit : tree.getFruits()){
                gameObjects().addGameObject(fruit, Layer.STATIC_OBJECTS);
                avatar.attach(fruit);
            }
        }
    }

    /**
     * Creates the day and night elements in the game world.
     * Includes sky, sun, halo, and night objects.
     */
    private void createDayNight(){
        //Sky
        gameObjects().addGameObject
                (Sky.create(windowController.getWindowDimensions()), Layer.BACKGROUND);

        //sun
        GameObject sun = Sun.create(windowController.getWindowDimensions(),CYCLE);
        gameObjects().addGameObject(sun, Layer.BACKGROUND);

        //halo
        GameObject sunHalo = SunHalo.create(sun);
        gameObjects().addGameObject(sunHalo, Layer.BACKGROUND);
        sunHalo.addComponent(deltaTime -> sunHalo.setCenter(sun.getCenter()));

        //night
        GameObject night = Night.create(windowController.getWindowDimensions(),CYCLE);
        gameObjects().addGameObject(night, Layer.FOREGROUND+NEXT_LAYER);
    }


    /**
     * Creates and sets up the game camera.
     */
    private void createCamera() {

        Vector2 window = new Vector2(windowController.getWindowDimensions().mult(0.5f));
        Vector2 cameraOffset =
                new Vector2(window.x()-avatar.getCenter().x(), window.y()-avatar.getCenter().y());

        setCamera(new Camera(
                avatar,
                cameraOffset,
                windowController.getWindowDimensions(),
                windowController.getWindowDimensions()
        ));
    }

    /**
     * Removes game objects within a specified x-coordinate range.
     *
     * @param xMin The minimum x-coordinate.
     * @param xMax The maximum x-coordinate.
     */
    private void removeObjectsInRange(int xMin, int xMax) {

        for (GameObject gameObject : gameObjects()) {
            if (gameObject.getTopLeftCorner().x() >= xMin
                    && gameObject.getTopLeftCorner().x() <= xMax) {
                if (gameObject instanceof Observer) {
                    avatar.remove((Observer) gameObject);
                }
                gameObjects().removeGameObject(gameObject, Layer.FOREGROUND);
                gameObjects().removeGameObject(gameObject, Layer.STATIC_OBJECTS);
            }
        }
    }

    /**
     * Updates the game state based on elapsed time.
     *
     * @param deltaTime The time elapsed since the last update.
     */
    @Override
    public void update(float deltaTime) {
        super.update(deltaTime);

        if (avatar.getCenter().x() > maxX) {
            maxX+= SCREEN_BLOCK;
            createTerrain(maxX, maxX + SCREEN_BLOCK);
            createFlora(maxX, maxX+SCREEN_BLOCK);
            removeObjectsInRange(minX - SCREEN_BLOCK, minX);
            minX += SCREEN_BLOCK;
        }

        if (avatar.getCenter().x() < minX) {
            minX-= SCREEN_BLOCK;
            createTerrain(minX-SCREEN_BLOCK, minX);
            createFlora(minX-SCREEN_BLOCK, minX);
            removeObjectsInRange(maxX, maxX+SCREEN_BLOCK);
            maxX -= SCREEN_BLOCK;
        }
    }

    /**
     * Entry point for running the Pepse game manager.
     *
     * @param args Command-line arguments (not used).
     */
    public static void main(String[] args) {
        new PepseGameManager().run();
    }
}

