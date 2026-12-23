
import greenfoot.*;

// ==========================================
// REQUIREMENT: INHERITANCE
// BossDrone inherits the shared health and
// scoring system from Enemy.
// ==========================================
public class BossDrone extends Enemy
{
    // Controls how quickly the drone follows the player.
    private int horizontalSpeed = 8;
    private int verticalSpeed = 8;

    // Controls how often the drone changes its movement.
    private int movementTimer = 0;

    // Controls how often the drone fires its laser.
    private int shootingTimer = 0;
    private int shootingInterval = 90;

    // Prevents repeated damage from the same collision.
    private boolean collisionDamageApplied = false;

    public BossDrone()
    {
        // Initial values for Boss 1 drones.
        super(0, 2, 150);

        // Awards 15 coins when destroyed.
        coinReward = 15;

        // Stagger the drones' first shots.
        shootingTimer = Greenfoot.getRandomNumber(60);

        drawDrone();
    }

    // ==========================================
    // BOSS DRONE DIFFICULTY SCALING
    // Reads the current Boss encounter number.
    // ==========================================

    @Override
    protected void addedToWorld(World world)
    {
        super.addedToWorld(world);

        if (!(world instanceof GameWorld))
        {
            return;
        }

        GameWorld game = (GameWorld)world;
        int encounter = game.getBossEncounterCount();

        // Boss 1 drones remain unchanged.
        if (encounter == 1)
        {
            return;
        }

        // Boss 2 drones.
        else if (encounter == 2)
        {
            health = 3;
            shootingInterval = 85;
        }

        // Boss 3 drones.
        else if (encounter == 3)
        {
            health = 3;
            horizontalSpeed = 9;
            verticalSpeed = 9;
            shootingInterval = 80;
        }

        // Boss 4 drones.
        else if (encounter == 4)
        {
            health = 4;
            horizontalSpeed = 9;
            verticalSpeed = 9;
            shootingInterval = 75;
        }

        // Boss 5 and later drones gradually become stronger.
        else
        {
            health = Math.min(
                6,
                4 + ((encounter - 4) / 2)
            );

            horizontalSpeed = Math.min(
                11,
                9 + ((encounter - 4) / 2)
            );

            verticalSpeed = horizontalSpeed;

            shootingInterval = Math.max(
                60,
                75 - ((encounter - 4) * 3)
            );
        }
    }

    // ==========================================
    // DRONE APPEARANCE
    // ==========================================

    private void drawDrone()
    {
        GreenfootImage image = new GreenfootImage(48, 38);

        // Dark outer armor.
        image.setColor(new Color(20, 8, 25));
        image.fillOval(2, 12, 44, 22);

        // Crimson central body.
        image.setColor(new Color(145, 10, 35));
        image.fillOval(7, 9, 34, 23);

        // Dark metallic cockpit.
        image.setColor(new Color(45, 5, 25));
        image.fillOval(14, 3, 20, 18);

        // Glowing red cockpit.
        image.setColor(new Color(255, 35, 55));
        image.fillOval(18, 7, 12, 10);

        // Bright central light.
        image.setColor(Color.WHITE);
        image.fillOval(22, 9, 4, 4);

        // Weapon lights.
        image.setColor(new Color(255, 70, 30));
        image.fillOval(5, 25, 7, 6);
        image.fillOval(36, 25, 7, 6);

        setImage(image);
    }

    // ==========================================
    // DRONE ACT METHOD
    // Handles movement, collision, and shooting.
    // ==========================================

    @Override
    public void act()
    {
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

        // Move toward the player's general area.
        movementTimer++;

        if (movementTimer >= 20)
        {
            movementTimer = 0;

            int targetX = player.getX();
            int targetY = player.getY() - 100;

            int differenceX = targetX - getX();
            int differenceY = targetY - getY();

            if (differenceX > 10)
            {
                setLocation(getX() + horizontalSpeed, getY());
            }
            else if (differenceX < -10)
            {
                setLocation(getX() - horizontalSpeed, getY());
            }

            if (differenceY > 10)
            {
                setLocation(getX(), getY() + verticalSpeed);
            }
            else if (differenceY < -10)
            {
                setLocation(getX(), getY() - verticalSpeed);
            }
        }

        // Keep drones inside the game window.
        int x = Math.max(30, Math.min(
            getWorld().getWidth() - 30, getX()
        ));

        int y = Math.max(40, Math.min(
            getWorld().getHeight() - 150, getY()
        ));

        setLocation(x, y);

        // ==========================================
        // PLAYER COLLISION DAMAGE
        // The drone damages the spaceship on contact.
        // ==========================================

        if (intersects(player) && !collisionDamageApplied)
        {
            player.takeDamage();
            collisionDamageApplied = true;
        }

        // Fire one laser toward the player.
        shootAtPlayer(player);
    }

    // ==========================================
    // DRONE SHOOTING
    // Fires an aimed laser after its cooldown.
    // ==========================================

    private void shootAtPlayer(Spaceship player)
    {
        shootingTimer++;

        if (shootingTimer >= shootingInterval)
        {
            shootingTimer = 0;

            // Create one laser.
            EnemyLaser laser = new EnemyLaser();

            // Add it to the world before aiming it.
            getWorld().addObject(
                laser,
                getX(),
                getY() + 20
            );

            // Aim toward the player's current position.
            laser.aimAt(player.getX(), player.getY());
        }
    }
}
