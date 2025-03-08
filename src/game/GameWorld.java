package game;

import city.cs.engine.*;
import org.jbox2d.common.Vec2;
import java.util.ArrayList;
import java.util.List;
import java.awt.Toolkit;
import java.awt.Dimension;


public class GameWorld extends World {
        private Player1 player;
        private List<Enemy> enemies;
        private List<Collectible> collectibles;

        // Dynamically determine screen dimensions
        public static final Dimension SCREEN_SIZE = Toolkit.getDefaultToolkit().getScreenSize();
        public static final int SCREEN_WIDTH = (int) SCREEN_SIZE.getWidth();
        public static final int SCREEN_HEIGHT = (int) SCREEN_SIZE.getHeight();
        public static final int GRID_WIDTH = 25; // Number of grid cells horizontally
        public static final int GRID_HEIGHT = 20; // Number of grid cells vertically
        public static final float CELL_SIZE = SCREEN_WIDTH / GRID_WIDTH; // Dynamically calculate cell size



        public GameWorld() {
                super();

                // Create the ground platform (base platform)
                Shape groundShape = new BoxShape(SCREEN_WIDTH / 2, CELL_SIZE / 2);
                StaticBody ground = new StaticBody(this, groundShape); // Provide 'this' (the World) and the shape
                ground.setPosition(new Vec2(0, -SCREEN_HEIGHT / 2 + CELL_SIZE / 2));

                // Create the player
                player = new Player1(this);
                player.setPosition(new Vec2(-SCREEN_WIDTH / 2 + CELL_SIZE, -SCREEN_HEIGHT / 2 + CELL_SIZE * 1.5f));

                // Initialize lists
                enemies = new ArrayList<>();
                collectibles = new ArrayList<>();

                // Create maze walls and platforms
                createMaze();
                createEnemies();
                createCollectibles();
        }

        public void createMaze() {


        }

        private void createEnemies() {
                // Create and position enemies
                for (int i = 0; i < 3; i++) {
                        Enemy enemy = new Enemy(this);
                        enemy.setPosition(new Vec2(
                                (float) (Math.random() * SCREEN_WIDTH - SCREEN_WIDTH / 2),
                                (float) (Math.random() * SCREEN_HEIGHT - SCREEN_HEIGHT / 2)
                        ));
                        enemies.add(enemy);
                }
        }

        private void createCollectibles() {
                // Create and position collectibles
                for (int i = 0; i < 5; i++) {
                        Collectible collectible = new Collectible(this);
                        collectible.setPosition(new Vec2(
                                (float) (Math.random() * SCREEN_WIDTH - SCREEN_WIDTH / 2),
                                (float) (Math.random() * SCREEN_HEIGHT - SCREEN_HEIGHT / 2)
                        ));
                        collectibles.add(collectible);
                }
        }

        // ... existing createMaze and createPlatform methods ...

        public Player1 getPlayer() {
                return player;
        }

        public List<Enemy> getEnemies() {
                return enemies;
        }

        public List<Collectible> getCollectibles() {
                return collectibles;
        }
}
