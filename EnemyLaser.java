
import greenfoot.*;

public class EnemyLaser extends Actor
{
    // REQUIREMENT: INHERITANCE
    // EnemyLaser is an Actor that moves independently.

    private double speed = 9;
    private double dx;
    private double dy = 1;

    // Keeps accurate movement when traveling diagonally.
    private double exactX;
    private double exactY;

    public EnemyLaser()
    {
        drawLaser();
    }

    // Records the starting position when the laser enters the world.
    protected void addedToWorld(World world)
    {
        exactX = getX();
        exactY = getY();
    }

    private void drawLaser()
    {
        GreenfootImage image = new GreenfootImage(10, 22);

        image.setColor(new Color(180, 40, 255));
        image.fillOval(0, 0, 10, 22);

        image.setColor(Color.WHITE);
        image.fillOval(3, 3, 4, 15);

        setImage(image);
    }

    // Aims the laser toward a target position.
    public void aimAt(int targetX, int targetY)
    {
        double differenceX = targetX - getX();
        double differenceY = targetY - getY();

        double distance = Math.sqrt(
            differenceX * differenceX +
            differenceY * differenceY
        );

        if (distance > 0)
        {
            dx = differenceX / distance;
            dy = differenceY / distance;
        }
    }

    public void act()
    {
        if (getWorld() == null)
        {
            return;
        }

        // Move using precise coordinates to prevent rounding problems.
        exactX += dx * speed;
        exactY += dy * speed;

        setLocation((int)Math.round(exactX),
                    (int)Math.round(exactY));

        // ==========================================
        // PLAYER DAMAGE
        // Check whether the laser has hit the spaceship.
        // ==========================================

        Spaceship player =
            (Spaceship)getOneIntersectingObject(Spaceship.class);

        if (player != null)
        {
            player.takeDamage();

            // Remove the laser after hitting the player.
            getWorld().removeObject(this);
            return;
        }

        // Remove the laser when it reaches any screen boundary.
        if (getX() < 0 ||
            getX() > getWorld().getWidth() ||
            getY() < 0 ||
            getY() >= getWorld().getHeight() - 10)
        {
            getWorld().removeObject(this);
        }
    }
}
