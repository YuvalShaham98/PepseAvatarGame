
package pepse.world.trees;

import danogl.GameObject;
import danogl.gui.rendering.Renderable;
import danogl.util.Vector2;
import pepse.world.Block;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

/**
 * Represents a tree object in the game consisting of a trunk, leaves, and fruits.
 * The tree is positioned at a specific location and can be created with random leaves and fruits.
 */
public class Tree extends GameObject {

    private static final int LEAVES_PER_SIDE = 4;
    private static final int BOTH_SIDES = 2;
    private static final int LEAVES_TILT = 3;
    private static final int FRUIT_TILT = 5;
    private static final int ODDS = 0;

    private final Trunk trunk;
    private final List<Leaf> leaves;
    private final List<Fruit> fruits;


    /**
     * Constructs a Tree object with specified position, trunk, leaves, and fruits.
     * The size of the tree is set based on the trunk's position.
     *
     * @param position The initial position of the tree in window coordinates (pixels).
     * @param trunk The trunk of the tree.
     * @param leaves The list of leaves on the tree.
     * @param fruits The list of fruits on the tree.
     * @param renderable The renderable object for visual representation of the tree.
     */
    public Tree(Vector2 position, Trunk trunk, List<Leaf> leaves, List<Fruit> fruits,
                Renderable renderable) {
        super(position, Vector2.ZERO, renderable); // Use default or calculated size
        this.trunk = trunk;
        this.leaves = leaves;
        this.fruits = fruits;

        this.setTopLeftCorner(trunk.getTopLeftCorner());
    }

    /**
     * Gets the trunk of the tree.
     *
     * @return The trunk of the tree.
     */
    public Trunk getTrunk() {
        return trunk;
    }

    /**
     * Gets the list of leaves on the tree.
     *
     * @return The list of leaves.
     */
    public List<Leaf> getLeaves() {
        return leaves;
    }

    /**
     * Gets the list of fruits on the tree.
     *
     * @return The list of fruits.
     */
    public List<Fruit> getFruits() {
        return fruits;
    }

    /**
     * Creates a new Tree object with specified position, maximum height, ground height,
     * random generator, and cycle for fruit animation.
     * The tree includes a trunk, leaves, and fruits.
     *
     * @param position The position of the tree's trunk.
     * @param maxHeight The maximum height of the tree.
     * @param groundHeight The height of the ground where the tree is planted.
     * @param random Random generator for positioning leaves and fruits.
     * @param cycle The cycle duration for fruit animation.
     * @return A new Tree object with the generated trunk, leaves, and fruits.
     */
    public static Tree create(int position, int maxHeight, float groundHeight, Random random, int cycle) {
        Trunk trunk = Trunk.create(position, maxHeight, groundHeight, LEAVES_PER_SIDE, random);
        List<Leaf> leaves = new ArrayList<>();
        List<Fruit> fruits = new ArrayList<>();
        fillTree(trunk.getTopLeftCorner(), leaves, fruits, random, cycle);
        return new Tree(trunk.getTopLeftCorner(), trunk, leaves, fruits, null);
    }

    /**
     * Fills the tree with leaves and fruits based on the trunk's position.
     * The number and type of leaves and fruits are determined randomly.
     *
     * @param trunkPos The position of the tree's trunk.
     * @param leaves The list to be filled with leaves.
     * @param fruits The list to be filled with fruits.
     * @param random Random generator for determining the placement of leaves and fruits.
     * @param cycle The cycle duration for fruit animation.
     */
    public static void fillTree(Vector2 trunkPos, List<Leaf> leaves, List<Fruit> fruits, Random random,
                                int cycle) {
        for (int i = 0; i < LEAVES_PER_SIDE * BOTH_SIDES; i++) {
            for (int j = 0; j < LEAVES_PER_SIDE * BOTH_SIDES; j++) {
                Vector2 elemPosition = new Vector2(
                        trunkPos.x() - LEAVES_PER_SIDE * Block.SIZE + i * Block.SIZE,
                        trunkPos.y() - LEAVES_PER_SIDE * Block.SIZE + j * Block.SIZE
                );
                if (random.nextInt(LEAVES_TILT) == ODDS) {
                    Leaf leaf = new Leaf(elemPosition);
                    leaves.add(leaf);

                } else if (random.nextInt(FRUIT_TILT) == ODDS) {
                    Fruit fruit = new Fruit(elemPosition, cycle);
                    fruits.add(fruit);
                }
            }
        }
    }
}
