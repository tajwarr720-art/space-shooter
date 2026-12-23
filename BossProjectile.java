
import greenfoot.*;

// ==========================================
// REQUIREMENT: INHERITANCE
// BossProjectile inherits from Greenfoot's Actor class.
// ==========================================
public class BossProjectile extends Actor
{
    private double speed = 7;

    // Direction of projectile movement.
    private double dx;
    private double dy;

    // Precise coordinates prevent diagonal movement problems.
    private double exactX;
    private double exactY;

    // Backup timer prevents projectiles from existing indefinitely.
    private int lifeTimer = 0;
    private final int MAX_LIFETIME = 180;

    public BossProjectile(
        double directionX,
        double directionY,
        int size,
        double projectileSpeed
    )
    {
        // Set the speed based on the Boss encounter.
        speed = projectileSpeed;

        // Calculate the direction's length.
        double distance = Math.sqrt(
            directionX * directionX +
            directionY * directionY
        );

        // Normalize direction so all projectiles move consistently.
        if (distance > 0)
        {
            dx = directionX / distance;
            dy = directionY / distance;
        }
        else
        {
            dx = 0;
            dy = 1;
        }

        drawProjectile(size);
    }

    // Remember the projectile's starting position.
    protected void addedToWorld(World world)
    {
        exactX = getX();
        exactY = getY();
    }

    // Draws a glowing crimson energy projectile.
    private void drawProjectile(int size)
    {
        GreenfootImage image = new GreenfootImage(size, size);

        image.setColor(new Color(100, 0, 10));
        image.fillOval(0, 0, size, size);

        image.setColor(new Color(220, 15, 30));
        image.fillOval(size / 6, size / 6,
                       size * 2 / 3, size * 2 / 3);

        image.setColor(new Color(255, 100, 35));
        image.fillOval(size / 3, size / 3,
                       size / 3, size / 3);

        image.setColor(Color.WHITE);
        image.fillOval(size * 2 / 5, size * 2 / 5,
                       size / 5, size / 5);

        setImage(image);
    }

    public void act()
    {
        if (getWorld() == null)
        {
            return;
        }

        // Count how long this projectile has existed.
        lifeTimer++;

        // Move using precise coordinates.
        exactX += dx * speed;
        exactY += dy * speed;

        setLocation(
            (int)Math.round(exactX),
            (int)Math.round(exactY)
        );

        // ==========================================
        // PLAYER DAMAGE
        // Check whether the Boss projectile hits
        // the player's spaceship.
        // ==========================================

        Spaceship player =
            (Spaceship)getOneIntersectingObject(Spaceship.class);

        if (player != null)
        {
            player.takeDamage();

            // Remove the projectile after impact.
            getWorld().removeObject(this);
            return;
        }

        // Remove the projectile when it leaves the visible screen.
        int halfWidth = getImage().getWidth() / 2;
        int halfHeight = getImage().getHeight() / 2;

        boolean outsideScreen =
            exactX < -halfWidth ||
            exactX > getWorld().getWidth() + halfWidth ||
            exactY < -halfHeight ||
            exactY > getWorld().getHeight() + halfHeight;

        // Also remove projectiles that exceed their maximum lifetime.
        if (outsideScreen || lifeTimer >= MAX_LIFETIME)
        {
            getWorld().removeObject(this);
        }
    }
}
