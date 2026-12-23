
import greenfoot.*;

// REQUIREMENT: INHERITANCE
// FighterUFO inherits the health and scoring system from Enemy.
public class FighterUFO extends Enemy
{
    private int direction = 1;
    private int horizontalSpeed = 2;

    // Separate multiplier for horizontal movement.
    // GameWorld can increase this slightly as waves progress.
    private double horizontalWaveMultiplier = 1.0;

    // Controls how often the Fighter UFO fires.
    private int shootingTimer = 0;
    private int shootingInterval = 35;

    public FighterUFO()
    {
        // Speed: 2, Health: 1, Points: 400
        super(2, 1, 400);

        // Awards 30 coins when destroyed.
        coinReward = 30;

        drawUFO();
    }

    // ==========================================
    // WAVE DIFFICULTY
    // Adjusts horizontal movement independently
    // from downward movement and shooting frequency.
    // ==========================================

    public void setHorizontalWaveMultiplier(double multiplier)
    {
        if (multiplier < 1.0)
        {
            horizontalWaveMultiplier = 1.0;
        }
        else
        {
            horizontalWaveMultiplier = multiplier;
        }
    }

    // REQUIREMENT: POLYMORPHISM
    // Overrides standard downward movement with diagonal movement.
    @Override
    public void moveEnemy()
    {
        int adjustedHorizontalSpeed =
            Math.max(1, (int)Math.round(horizontalSpeed * horizontalWaveMultiplier));

        setLocation(
            getX() + (adjustedHorizontalSpeed * direction),
            getY() + getWaveAdjustedSpeed()
        );

        // Reverse direction near the screen edges.
        if (getX() >= getWorld().getWidth() - 40)
        {
            direction = -1;
        }
        else if (getX() <= 40)
        {
            direction = 1;
        }
    }

    public void act()
    {
        // Run inherited movement.
        super.act();

        if (getWorld() == null)
        {
            return;
        }

        // Find the player's spaceship.
        java.util.List<Spaceship> players =
            getWorld().getObjects(Spaceship.class);

        if (players.isEmpty())
        {
            return;
        }

        Spaceship player = players.get(0);

        // Stop firing once the Fighter passes the spaceship.
        if (getY() >= player.getY())
        {
            return;
        }

        // Fire periodically while above the spaceship.
        shootingTimer++;

        if (shootingTimer >= shootingInterval)
        {
            fireLasers();
            shootingTimer = 0;
        }
    }

    // Fires two lasers straight downward.
    private void fireLasers()
    {
        // Left laser.
        EnemyLaser laser1 = new EnemyLaser();
        getWorld().addObject(laser1, getX() - 20, getY() + 25);

        // Set the direction straight down.
        laser1.aimAt(getX() - 20, getY() + 200);

        // Right laser.
        EnemyLaser laser2 = new EnemyLaser();
        getWorld().addObject(laser2, getX() + 20, getY() + 25);

        // Set the direction straight down.
        laser2.aimAt(getX() + 20, getY() + 200);
    }

    // Draws the standard silver-and-blue Fighter UFO.
    private void drawUFO()
    {
        GreenfootImage image = new GreenfootImage(75, 55);

        // Metallic silver body.
        image.setColor(new Color(155, 165, 180));
        image.fillOval(5, 15, 65, 30);

        image.setColor(Color.DARK_GRAY);
        image.drawOval(5, 15, 65, 30);

        // Blue cockpit.
        image.setColor(new Color(45, 155, 230));
        image.fillOval(22, 3, 30, 25);

        image.setColor(new Color(190, 230, 255));
        image.fillOval(29, 7, 10, 7);

        // Red lights underneath.
        image.setColor(Color.RED);
        image.fillOval(15, 30, 9, 9);
        image.fillOval(32, 34, 9, 9);
        image.fillOval(51, 30, 9, 9);

        setImage(image);
    }
}
