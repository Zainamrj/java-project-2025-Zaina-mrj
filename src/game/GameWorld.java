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

        public static final Dimension SCREEN_SIZE = Toolkit.getDefaultToolkit().getScreenSize();
        public static final int SCREEN_WIDTH = (int) SCREEN_SIZE.getWidth();
        public static final int SCREEN_HEIGHT = (int) SCREEN_SIZE.getHeight();
        public static final int GRID_WIDTH = 25;
        public static final int GRID_HEIGHT = 20;
        public static final float CELL_SIZE = SCREEN_WIDTH / GRID_WIDTH;

        public GameWorld() {
                super();

                Shape groundShape = new BoxShape(SCREEN_WIDTH / 2, CELL_SIZE / 2);
                StaticBody ground = new StaticBody(this, groundShape);
                ground.setPosition(new Vec2(0, -SCREEN_HEIGHT / 2 + CELL_SIZE / 2));

                player = new Player1(this);
                player.setPosition(new Vec2(0, 0));

                enemies = new ArrayList<>();
                collectibles = new ArrayList<>();

                createMaze();
                createEnemies();
                createCollectibles();
        }

        public void createMaze() {
                int[][] mazeLayout = {
                        {1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1},
                        {1,0,0,0,0,0,1,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,1},
                        {1,0,1,1,1,0,1,0,1,1,1,1,1,1,1,0,1,1,0,1,1,1,1,0,1},
                        {1,0,1,0,0,0,1,0,0,0,0,0,0,0,1,0,0,1,0,0,0,0,1,0,1},
                        {1,0,1,0,1,1,1,1,1,1,1,1,1,0,1,1,0,1,0,1,1,0,1,0,1},
                        {1,0,1,0,0,0,0,0,0,0,0,0,1,0,0,1,0,1,0,1,0,0,1,0,1},
                        {1,0,1,1,1,1,1,1,1,1,1,0,1,1,0,1,0,1,0,1,0,1,1,0,1},
                        {1,0,0,0,0,0,0,0,0,0,1,0,0,1,0,1,0,1,0,1,0,0,0,0,1},
                        {1,1,1,1,1,1,1,1,1,0,1,1,0,1,0,1,0,1,0,1,1,1,1,0,1},
                        {1,0,0,0,0,0,0,0,1,0,0,1,0,1,0,1,0,1,0,0,0,0,1,0,1},
                        {1,0,1,1,1,1,1,0,1,1,0,1,0,1,0,1,0,1,1,1,1,0,1,0,1},
                        {1,0,0,0,0,0,1,0,0,1,0,1,0,1,0,1,0,0,0,0,1,0,1,0,1},
                        {1,1,1,1,1,0,1,1,0,1,0,1,0,1,0,1,1,1,1,0,1,0,1,0,1},
                        {1,0,0,0,0,0,0,1,0,1,0,0,0,1,0,0,0,0,1,0,1,0,1,0,1},
                        {1,0,1,1,1,1,0,1,0,1,1,1,1,1,1,1,1,0,1,0,1,0,1,0,1},
                        {1,0,1,0,0,1,0,1,0,0,0,0,0,0,0,0,1,0,1,0,1,0,1,0,1},
                        {1,0,1,0,0,1,0,1,1,1,1,1,1,1,1,0,1,0,1,0,1,0,1,0,1},
                        {1,0,1,0,0,1,0,0,0,0,0,0,0,0,0,0,1,0,0,0,1,0,0,0,1},
                        {1,0,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,0,1},
                        {1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1}
                };

                for (int y = 0; y < GRID_HEIGHT; y++) {
                        for (int x = 0; x < GRID_WIDTH; x++) {
                                if (mazeLayout[y][x] == 1) {
                                        new Platform(this, x, y);
                                }
                        }
                }
        }

        private void createEnemies() {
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
                for (int i = 0; i < 5; i++) {
                        Collectible collectible = new Collectible(this);
                        collectible.setPosition(new Vec2(
                                (float) (Math.random() * SCREEN_WIDTH - SCREEN_WIDTH / 2),
                                (float) (Math.random() * SCREEN_HEIGHT - SCREEN_HEIGHT / 2)
                        ));
                        collectibles.add(collectible);
                }
        }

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
