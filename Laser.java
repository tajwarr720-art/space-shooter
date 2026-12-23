
import greenfoot.*;

// ==========================================
// REQUIREMENT: INHERITANCE
// Laser inherits from Greenfoot's Actor class.
// Supports multiple projectile types.
// ==========================================
public class Laser extends Actor
{
    private int horizontalSpeed;
    private int verticalSpeed;
    private int damage;
    private int weaponType;

    // Weapon type identifiers.
    private static final int STANDARD = 0;
    private static final int DUAL = 1;
    private static final int SPREAD = 2;
    private static final int RAPID = 3;
    private static final int PLASMA = 4;

    public Laser()
    {
        this(0, -10, 1, STANDARD);
    }

    public Laser(int horizontalSpeed, int verticalSpeed,
                 int damage, int weaponType)
    {
        this.horizontalSpeed = horizontalSpeed;
        this.verticalSpeed = verticalSpeed;
        this.damage = damage;
        this.weaponType = weaponType;

        // ==========================================
        // LASER VELOCITY UPGRADE
        // Each level increases projectile speed by 15%.
        // ==========================================
        int velocityLevel =
            UpgradeManager.getLaserVelocityLevel();

        double speedMultiplier =
            1.0 + (velocityLevel * 0.15);

        this.horizontalSpeed =
            (int)Math.round(this.horizontalSpeed * speedMultiplier);

        this.verticalSpeed =
            (int)Math.round(this.verticalSpeed * speedMultiplier);

        drawLaser();
    }

    // ==========================================
    // PROJECTILE DESIGN
    // Gives each weapon a different appearance.
    // ==========================================
    private void drawLaser()
    {
        int width = 8;
        int height = 25;
        Color laserColor = Color.RED;

        if (weaponType == DUAL)
        {
            laserColor = new Color(50, 210, 255);
        }
        else if (weaponType == SPREAD)
        {
            laserColor = new Color(255, 210, 60);
        }
        else if (weaponType == RAPID)
        {
            width = 6;
            height = 17;
            laserColor = new Color(80, 255, 180);
        }
        else if (weaponType == PLASMA)
        {
            width = 18;
            height = 32;
            laserColor = new Color(190, 65, 255);
        }

        GreenfootImage laser = new GreenfootImage(width, height);

        laser.setColor(laserColor);
        laser.fillRect(0, 0, width, height);

        laser.setColor(Color.WHITE);

        if (weaponType == PLASMA)
        {
            laser.fillOval(5, 3, 8, 26);
        }
        else
        {
            laser.fillRect(width / 2 - 1, 2, 2, height - 4);
        }

        setImage(laser);
    }

    public void act()
    {
        World world = getWorld();

        if (world == null)
        {
            return;
        }

        // Move the projectile using its upgraded speed.
        setLocation(
            getX() + horizontalSpeed,
            getY() + verticalSpeed
        );

        // Check whether the projectile hits an enemy.
        Enemy enemy =
            (Enemy)getOneIntersectingObject(Enemy.class);

        if (enemy != null)
        {
            // ==========================================
            // CRITICAL STRIKE UPGRADE
            // Each level adds a 10% chance of dealing
            // double damage when the laser hits an enemy.
            // ==========================================
            int criticalLevel =
                UpgradeManager.getCriticalStrikeLevel();

            int damageDealt = damage;

            int criticalChance = criticalLevel * 10;

            if (Greenfoot.getRandomNumber(100) < criticalChance)
            {
                damageDealt = damage * 2;
            }

            enemy.takeDamage(damageDealt);

            world.removeObject(this);
            return;
        }

        // Get the projectile's dimensions.
        int halfWidth = getImage().getWidth() / 2;
        int halfHeight = getImage().getHeight() / 2;

        // Remove the laser when it reaches a screen boundary.
        // This prevents it from becoming stuck at the edges
        // of the bounded Greenfoot world.
        if (getY() <= halfHeight ||
            getY() >= world.getHeight() - halfHeight ||
            getX() <= halfWidth ||
            getX() >= world.getWidth() - halfWidth)
        {
            world.removeObject(this);
        }
    }
}
