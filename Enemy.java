
import greenfoot.*;

public class Enemy extends Actor
{
    // ==========================================
    // REQUIREMENT: INHERITANCE
    // Enemy inherits from Greenfoot's Actor class.
    // UFO subclasses inherit these shared properties.
    // ==========================================

    protected int speed;
    protected int health;
    protected int points;
    protected int coinReward;

    // ==========================================
    // WAVE DIFFICULTY
    // Controls downward movement scaling.
    // ==========================================

    protected double waveSpeedMultiplier = 1.0;

    // Prevents repeated collision damage.
    private boolean collisionDamageApplied = false;

    // Prevents an enemy from being destroyed more than once.
    private boolean destructionStarted = false;

    public Enemy(int speed, int health, int points)
    {
        this.speed = speed;
        this.health = health;
        this.points = points;
        this.coinReward = 5;
    }

    // Sets the downward movement multiplier.
    public void setWaveSpeedMultiplier(double multiplier)
    {
        if (multiplier < 1.0)
        {
            waveSpeedMultiplier = 1.0;
        }
        else
        {
            waveSpeedMultiplier = multiplier;
        }
    }

    // Calculates the enemy's downward speed.
    protected int getWaveAdjustedSpeed()
    {
        return Math.max(1, (int)Math.round(speed * waveSpeedMultiplier));
    }

    public void moveEnemy()
    {
        setLocation(getX(), getY() + getWaveAdjustedSpeed());
    }

    public void takeDamage(int damage)
    {
        if (destructionStarted || getWorld() == null) return;
        if (damage <= 0) return;

        health -= damage;

        if (health <= 0)
        {
            destroyEnemy();
        }
    }

    // ==========================================
    // ENEMY DESTRUCTION
    // Awards score and coins when an enemy
    // is defeated by the player.
    // ==========================================

    protected void destroyEnemy()
    {
        if (destructionStarted || getWorld() == null) return;

        destructionStarted = true;
        Greenfoot.playSound("explosion.mp3");

        World currentWorld = getWorld();
        int x = getX();
        int y = getY();

        if (currentWorld instanceof GameWorld)
        {
            GameWorld game = (GameWorld)currentWorld;

            // Award score and coins.
            game.addScore(points);
            CoinManager.addCoins(coinReward);
        }

        // Create the explosion effect.
        currentWorld.addObject(new Explosion(), x, y);

        // Remove the defeated enemy.
        currentWorld.removeObject(this);
    }

    public int getPoints()
    {
        return points;
    }

    public int getCoinReward()
    {
        return coinReward;
    }

    public void act()
    {
        if (getWorld() == null || destructionStarted) return;

        moveEnemy();

        if (getWorld() == null) return;

        Spaceship player =
            (Spaceship)getOneIntersectingObject(Spaceship.class);

        if (player != null && !collisionDamageApplied)
        {
            player.takeDamage();
            collisionDamageApplied = true;
        }

        int removalPoint =
            getWorld().getHeight() - getImage().getHeight() / 2 + 10;

        if (getY() >= removalPoint)
        {
            java.util.List<Spaceship> players =
                getWorld().getObjects(Spaceship.class);

            if (!players.isEmpty())
            {
                players.get(0).takeDamage();
            }

            // Escaped enemies are removed but do not count as kills.
            getWorld().removeObject(this);
        }
    }
}
