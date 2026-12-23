
import greenfoot.*;

// ==========================================
// REQUIREMENT: INHERITANCE
// BossUFO inherits the shared health and scoring
// system from Enemy.
// ==========================================
public class BossUFO extends Enemy
{
    // Boss health increases with each encounter.
    private int maxHealth = 100;

    // ==========================================
    // BOSS MOVEMENT
    // Bosses remain at their original vertical position.
    // Later Bosses gain controlled horizontal movement.
    // ==========================================

    private int encounterNumber = 1;
    private int originalY;

    private int movementSpeed = 0;
    private int movementDirection = 1;

    private int minimumX;
    private int maximumX;

    private int movementChangeTimer = 0;
    private boolean movementConfigured = false;

    // Prevents repeated collision damage.
    private boolean collisionDamageApplied = false;

    // Controls how often the Boss attacks.
    private int attackTimer = 0;

    // Tracks which attack comes next.
    private int attackPattern = 0;

    // Controls the drone deployment phase.
    private boolean droneDeploymentTriggered = false;
    private boolean dronesActive = false;

    public BossUFO()
    {
        // Initial values for Boss 1.
        super(0, 100, 2000);

        // Awards 500 coins when the Boss is defeated.
        coinReward = 500;

        drawBoss();
    }

    // ==========================================
    // BOSS DIFFICULTY SCALING
    // Each encounter increases health by 25.
    // Maximum Boss health is capped at 300.
    // ==========================================

    private void configureDifficulty()
    {
        maxHealth = Math.min(
            300,
            100 + ((encounterNumber - 1) * 25)
        );

        // Set the Boss's health to its new maximum.
        health = maxHealth;

        drawBoss();
    }

    // ==========================================
    // BOSS PROJECTILE SPEED SCALING
    // Later Bosses fire faster projectiles.
    // Maximum projectile speed is 10.
    // ==========================================

    private double getProjectileSpeed()
    {
        return Math.min(
            10.0,
            7.0 + ((encounterNumber - 1) * 0.5)
        );
    }

    // ==========================================
    // BOSS MOVEMENT CONFIGURATION
    // Reads the encounter number from GameWorld.
    // ==========================================

    private void configureMovement()
    {
        World currentWorld = getWorld();

        if (!(currentWorld instanceof GameWorld))
        {
            return;
        }

        GameWorld game = (GameWorld)currentWorld;

        encounterNumber = game.getBossEncounterCount();

        // Apply health scaling for this encounter.
        configureDifficulty();

        originalY = getY();

        // Keep the entire Boss sprite inside the screen.
        int halfWidth = getImage().getWidth() / 2;

        minimumX = halfWidth + 10;
        maximumX = getWorld().getWidth() - halfWidth - 10;

        // Boss 1 remains completely stationary.
        if (encounterNumber == 1)
        {
            movementSpeed = 0;
        }
        // Boss 2 moves slowly within a small area.
        else if (encounterNumber == 2)
        {
            movementSpeed = 1;
            minimumX = 380;
            maximumX = 580;
        }
        // Boss 3 gets a wider movement area.
        else if (encounterNumber == 3)
        {
            movementSpeed = 1;
            minimumX = 300;
            maximumX = 660;
        }
        // Boss 4 becomes faster and less predictable.
        else if (encounterNumber == 4)
        {
            movementSpeed = 2;
            minimumX = 220;
            maximumX = 740;
        }
        // Later Bosses gradually become faster.
        else
        {
            movementSpeed = Math.min(
                4,
                2 + ((encounterNumber - 5) / 2)
            );
        }

        // Start with a random direction for later Bosses.
        if (encounterNumber >= 4)
        {
            if (Greenfoot.getRandomNumber(2) == 0)
            {
                movementDirection = -1;
            }
            else
            {
                movementDirection = 1;
            }

            movementChangeTimer =
                100 + Greenfoot.getRandomNumber(81);
        }

        movementConfigured = true;
    }

    // ==========================================
    // BOSS MOVEMENT
    // The Boss moves horizontally only.
    // It never moves below its original Y position.
    // ==========================================

    private void moveBoss()
    {
        if (movementSpeed <= 0)
        {
            return;
        }

        // Later Bosses occasionally change direction.
        if (encounterNumber >= 4)
        {
            movementChangeTimer--;

            if (movementChangeTimer <= 0)
            {
                if (Greenfoot.getRandomNumber(2) == 0)
                {
                    movementDirection *= -1;
                }

                movementChangeTimer =
                    100 + Greenfoot.getRandomNumber(81);
            }
        }

        int nextX =
            getX() + (movementSpeed * movementDirection);

        // Reverse direction at the horizontal boundaries.
        if (nextX <= minimumX)
        {
            nextX = minimumX;
            movementDirection = 1;
        }
        else if (nextX >= maximumX)
        {
            nextX = maximumX;
            movementDirection = -1;
        }

        // Only horizontal movement is allowed.
        // originalY never changes.
        setLocation(nextX, originalY);
    }

    // ==========================================
    // DAMAGE AND HEALTH BAR
    // ==========================================

    @Override
    public void takeDamage(int damage)
    {
        World currentWorld = getWorld();

        super.takeDamage(damage);

        if (currentWorld != null)
        {
            // If the Boss is defeated, remove any remaining drones.
            if (getWorld() == null)
            {
                currentWorld.removeObjects(
                    currentWorld.getObjects(BossDrone.class)
                );
            }
            else
            {
                drawBoss();
            }
        }
    }

    // ==========================================
    // BOSS ATTACK FREQUENCY
    // Later encounters attack more frequently.
    // Minimum intervals prevent excessive difficulty.
    // ==========================================

    private int getAttackInterval()
    {
        int additionalEncounters = encounterNumber - 1;

        if (health > maxHealth / 10)
        {
            return Math.max(
                65,
                100 - (additionalEncounters * 5)
            );
        }
        else if (health >= Math.max(
            1,
            (int)Math.ceil(maxHealth * 0.06)
        ))
        {
            return Math.max(
                30,
                65 - (additionalEncounters * 4)
            );
        }
        else
        {
            return Math.max(
                20,
                45 - (additionalEncounters * 3)
            );
        }
    }

    // ==========================================
    // BOSS ACT METHOD
    // Overrides Enemy.act() so the inherited
    // downward movement is never executed.
    //
    // Collision handling is preserved separately.
    // ==========================================

    @Override
    public void act()
    {
        if (getWorld() == null)
        {
            return;
        }

        // Configure movement and difficulty after entering GameWorld.
        if (!movementConfigured)
        {
            configureMovement();
        }

        // Move horizontally according to encounter difficulty.
        moveBoss();

        // Preserve the inherited player collision behavior.
        Spaceship player =
            (Spaceship)getOneIntersectingObject(Spaceship.class);

        if (player != null && !collisionDamageApplied)
        {
            player.takeDamage();
            collisionDamageApplied = true;
        }

        if (getWorld() == null)
        {
            return;
        }

        // Deploy drones once when Boss reaches 10% health.
        int droneHealthThreshold = Math.max(1, maxHealth / 10);

        if (health <= droneHealthThreshold &&
            !droneDeploymentTriggered)
        {
            deployDrones();
            return;
        }

        // Pause Boss attacks while drones are alive.
        if (dronesActive)
        {
            checkDronesDefeated();
            return;
        }

        // Count frames until the next Boss attack.
        attackTimer++;

        if (attackTimer >= getAttackInterval())
        {
            performAttack();
            attackTimer = 0;
        }
    }

    // ==========================================
    // DRONE DEPLOYMENT
    // Releases four attack drones.
    // ==========================================

    private void deployDrones()
    {
        droneDeploymentTriggered = true;
        dronesActive = true;

        attackTimer = 0;
        attackPattern = 0;

        getWorld().addObject(
            new BossDrone(), getX() - 150, getY() + 110
        );

        getWorld().addObject(
            new BossDrone(), getX() - 50, getY() + 110
        );

        getWorld().addObject(
            new BossDrone(), getX() + 50, getY() + 110
        );

        getWorld().addObject(
            new BossDrone(), getX() + 150, getY() + 110
        );
    }

    // Checks whether every deployed drone has been destroyed.
    private void checkDronesDefeated()
    {
        java.util.List<BossDrone> drones =
            getWorld().getObjects(BossDrone.class);

        if (drones.isEmpty())
        {
            dronesActive = false;
            attackTimer = 0;
        }
    }

    // ==========================================
    // BOSS ATTACK SYSTEM
    // ==========================================

    private void performAttack()
    {
        // First phase: triple laser only.
        if (health > maxHealth / 10)
        {
            fireTripleLaser();
        }

        // Second phase: alternate between two attacks.
        else if (health >= Math.max(
            1,
            (int)Math.ceil(maxHealth * 0.06)
        ))
        {
            if (attackPattern == 0)
            {
                fireTripleLaser();
                attackPattern = 1;
            }
            else
            {
                fireSpreadAttack();
                attackPattern = 0;
            }
        }

        // Final phase: use all three attacks.
        else
        {
            if (attackPattern == 0)
            {
                fireTripleLaser();
            }
            else if (attackPattern == 1)
            {
                fireSpreadAttack();
            }
            else
            {
                fireEnergyBlast();
            }

            attackPattern++;

            if (attackPattern > 2)
            {
                attackPattern = 0;
            }
        }
    }

    // ATTACK 1: Fires three projectiles downward.
    private void fireTripleLaser()
    {
        fireProjectile(-65, 0, 1, 18);
        fireProjectile(0, 0, 1, 18);
        fireProjectile(65, 0, 1, 18);
    }

    // ATTACK 2: Fires five projectiles in different directions.
    private void fireSpreadAttack()
    {
        fireProjectile(-65, 0, 1, 18);
        fireProjectile(-35, -0.5, 1, 18);
        fireProjectile(0, 0, 1, 18);
        fireProjectile(35, 0.5, 1, 18);
        fireProjectile(65, 0, 1, 18);
    }

    // ATTACK 3: Aims a large projectile toward the player.
    private void fireEnergyBlast()
    {
        java.util.List<Spaceship> players =
            getWorld().getObjects(Spaceship.class);

        if (players.isEmpty())
        {
            return;
        }

        Spaceship player = players.get(0);

        int startX = getX();
        int startY = getY() + 65;

        double directionX = player.getX() - startX;
        double directionY = player.getY() - startY;

        BossProjectile blast = new BossProjectile(
            directionX,
            directionY,
            32,
            getProjectileSpeed()
        );

        getWorld().addObject(blast, startX, startY);
    }

    // Creates a projectile at a selected position.
    private void fireProjectile(
        int offsetX,
        double directionX,
        double directionY,
        int size
    )
    {
        BossProjectile projectile = new BossProjectile(
            directionX,
            directionY,
            size,
            getProjectileSpeed()
        );

        getWorld().addObject(
            projectile,
            getX() + offsetX,
            getY() + 65
        );
    }

    // ==========================================
    // BOSS APPEARANCE AND HEALTH BAR
    // ==========================================

    private void drawBoss()
    {
        GreenfootImage image = new GreenfootImage(240, 160);

        // BOSS HEALTH BAR
        int barWidth = 100;
        int barHeight = 8;
        int barX = 70;
        int barY = 2;

        image.setColor(Color.BLACK);
        image.fillRect(barX, barY, barWidth, barHeight);

        int healthWidth = (int)(
            (double)health / maxHealth * barWidth
        );

        if (health > 0)
        {
            image.setColor(new Color(255, 20, 35));
            image.fillRect(barX, barY, healthWidth, barHeight);
        }

        image.setColor(Color.WHITE);
        image.drawRect(barX, barY, barWidth, barHeight);

        // OUTER ARMOR - DARK BLACK
        image.setColor(new Color(20, 10, 18));

        int[] outerX = {
            120, 205, 238, 215, 190, 165,
            120, 75, 50, 25, 2
        };

        int[] outerY = {
            8, 35, 105, 115, 95, 125,
            150, 125, 95, 115, 105
        };

        image.fillPolygon(outerX, outerY, outerX.length);

        // CRIMSON ARMOR PLATING
        image.setColor(new Color(105, 5, 25));

        int[] armorX = {
            120, 195, 220, 185, 155,
            120, 85, 55, 20, 45
        };

        int[] armorY = {
            22, 45, 95, 105, 85,
            125, 85, 105, 95, 45
        };

        image.fillPolygon(armorX, armorY, armorX.length);

        // CENTRAL ARMORED BODY
        image.setColor(new Color(35, 12, 22));

        image.fillPolygon(
            new int[] {120, 155, 170, 150, 120, 90, 70},
            new int[] {12, 48, 105, 135, 150, 135, 105},
            7
        );

        image.setColor(new Color(145, 15, 35));

        image.fillPolygon(
            new int[] {120, 105, 110, 120, 130, 135},
            new int[] {18, 55, 105, 130, 105, 55},
            6
        );

        // GLOWING CENTRAL REACTOR
        image.setColor(new Color(90, 0, 10));
        image.fillOval(96, 52, 48, 48);

        image.setColor(new Color(210, 10, 25));
        image.fillOval(102, 58, 36, 36);

        image.setColor(new Color(255, 65, 35));
        image.fillOval(110, 66, 20, 20);

        image.setColor(Color.WHITE);
        image.fillOval(117, 72, 7, 7);

        // WEAPON CANNONS
        image.setColor(Color.BLACK);
        image.fillOval(25, 78, 20, 18);
        image.fillOval(195, 78, 20, 18);

        image.setColor(new Color(255, 20, 30));
        image.fillOval(31, 83, 9, 9);
        image.fillOval(200, 83, 9, 9);

        // ARMOR DETAILS
        image.setColor(new Color(180, 20, 40));

        image.drawLine(55, 55, 85, 75);
        image.drawLine(185, 55, 155, 75);
        image.drawLine(35, 105, 75, 115);
        image.drawLine(205, 105, 165, 115);

        // SHARP WING EDGES
        image.setColor(new Color(220, 25, 45));

        image.drawLine(10, 105, 55, 95);
        image.drawLine(230, 105, 185, 95);

        setImage(image);
    }
}
