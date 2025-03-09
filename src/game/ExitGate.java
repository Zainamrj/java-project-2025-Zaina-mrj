package game;

import city.cs.engine.*;
import org.jbox2d.common.Vec2;

public class ExitGate extends StaticBody implements SensorListener {

    private static final Shape gateShape = new BoxShape(1.5f, 2f);
    private GameWorld gameWorld;
    private Sensor gateSensor;

    public ExitGate(GameWorld world, Vec2 position) {
        super(world, gateShape);
        this.gameWorld = world;
        this.setPosition(position);

        // Add the gate image
        addImage(new BodyImage("data/exit.png", 4f));

        // Create a sensor around the gate to detect the player
        Shape sensorShape = new BoxShape(2f, 2.5f);
        gateSensor = new Sensor(this, sensorShape);
        gateSensor.addSensorListener(this);
    }

    @Override
    public void beginContact(SensorEvent e) {
        if (e.getContactBody() instanceof Player) {
            // Check if the player has enough score to exit
            if (gameWorld.getPlayer().getScore() >= gameWorld.getWinScore()) {
                gameWorld.setLevelCompleted(true);
            } else {
                // Display hint that more points are needed
                gameWorld.showMessage("Collect more points to unlock the exit gate!");
            }
        }
    }

    @Override
    public void endContact(SensorEvent e) {
        // Clear any messages when player leaves sensor area
        if (e.getContactBody() instanceof Player) {
            gameWorld.clearMessage();
        }
    }
}