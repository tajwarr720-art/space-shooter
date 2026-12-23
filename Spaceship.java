import greenfoot.*;

public class Spaceship extends Actor
{
    // ==========================================
    // REQUIREMENT: INHERITANCE
    // Spaceship inherits from Greenfoot's Actor class.
    // ==========================================

    private int speed;
    private int shootingCooldown = 0;
    private int maximumShootingCooldown;
    private int maxHealth;
    private int health;

    private int equippedWeapon;
    private int projectileDamage;
    private int equippedShip;

    // Damage protection.
    private int invulnerabilityTimer = 0;
    private final int INVULNERABILITY_DURATION = 75;

    private boolean isVisible = true;
    private boolean destructionStarted = false;

    // Energy shield.
    private int shieldLevel;
    private int shieldRechargeTimer = 0;

    public Spaceship()
    {
        speed = 5 + UpgradeManager.getEngineLevel();

        maxHealth =
            6 + (UpgradeManager.getArmorLevel() * 2);

        health = maxHealth;

        shieldLevel = UpgradeManager.getShieldLevel();

        equippedWeapon = UpgradeManager.getEquippedWeapon();
        equippedShip = UpgradeManager.getEquippedShip();

        projectileDamage =
            1 + UpgradeManager.getDamageLevel();

        if (equippedWeapon == UpgradeManager.PLASMA_CANNON)
        {
            projectileDamage =
                3 + (UpgradeManager.getDamageLevel() * 2);
        }

        int baseCooldown = 15;

        if (equippedWeapon == UpgradeManager.DUAL_CANNONS)
            baseCooldown = 18;
        else if (equippedWeapon == UpgradeManager.TRIPLE_SPREAD)
            baseCooldown = 20;
        else if (equippedWeapon == UpgradeManager.RAPID_PULSE)
            baseCooldown = 5;
        else if (equippedWeapon == UpgradeManager.PLASMA_CANNON)
            baseCooldown = 30;

        maximumShootingCooldown = Math.max(
            2,
            baseCooldown -
            (UpgradeManager.getFireRateLevel() * 3)
        );

        drawSpaceship();
    }

    // ==========================================
    // SELECTS THE EQUIPPED SHIP DESIGN
    // ==========================================
    private void drawSpaceship()
    {
        if (equippedShip == 2)
            drawMarkII();
        else if (equippedShip == 3)
            drawMarkIII();
        else if (equippedShip == 4)
            drawMarkIV();
        else if (equippedShip == 5)
            drawMarkV();
        else
            drawMarkI();
    }

    // ==========================================
    // MARK I - INTERCEPTOR
    // Compact, balanced silver fighter.
    // ==========================================
    private void drawMarkI()
    {
        GreenfootImage ship = new GreenfootImage(100, 120);

        ship.setColor(new Color(55, 75, 100));
        int[] wingX = {45, 5, 12, 30, 50, 70, 88, 95, 55};
        int[] wingY = {35, 72, 95, 85, 105, 85, 95, 72, 35};
        ship.fillPolygon(wingX, wingY, 9);

        ship.setColor(new Color(150, 170, 190));
        ship.drawLine(45, 40, 14, 78);
        ship.drawLine(55, 40, 86, 78);

        ship.setColor(new Color(105, 125, 150));
        int[] bodyX = {50, 35, 29, 35, 42, 50, 58, 65, 71, 65};
        int[] bodyY = {3, 35, 75, 98, 112, 118, 112, 98, 75, 35};
        ship.fillPolygon(bodyX, bodyY, 10);

        ship.setColor(new Color(25, 35, 55));
        ship.drawPolygon(bodyX, bodyY, 10);

        ship.setColor(new Color(175, 190, 205));
        int[] armorX = {50, 42, 42, 50, 58, 58};
        int[] armorY = {12, 42, 83, 100, 83, 42};
        ship.fillPolygon(armorX, armorY, 6);

        ship.setColor(new Color(15, 110, 190));
        ship.fillOval(38, 35, 24, 35);

        ship.setColor(new Color(90, 220, 255));
        ship.fillOval(42, 39, 15, 23);

        ship.setColor(Color.WHITE);
        ship.drawLine(44, 42, 49, 48);

        ship.setColor(new Color(255, 45, 45));
        ship.fillOval(12, 72, 10, 10);
        ship.fillOval(78, 72, 10, 10);

        ship.setColor(new Color(35, 45, 65));
        ship.fillRect(30, 91, 13, 17);
        ship.fillRect(57, 91, 13, 17);

        ship.setColor(new Color(40, 140, 255));
        ship.fillOval(31, 103, 11, 14);
        ship.fillOval(58, 103, 11, 14);

        ship.setColor(new Color(160, 230, 255));
        ship.fillOval(34, 106, 5, 8);
        ship.fillOval(61, 106, 5, 8);

        setImage(ship);
    }

    // ==========================================
    // MARK II - SHUTTLE
    // Wide, streamlined white-and-cyan spacecraft.
    // ==========================================
    private void drawMarkII()
    {
        GreenfootImage ship = new GreenfootImage(120, 130);

        // Broad shuttle wings.
        ship.setColor(new Color(180, 195, 210));
        int[] wingX = {48, 5, 2, 18, 42, 60, 78, 102, 118, 115, 72};
        int[] wingY = {35, 48, 78, 91, 84, 100, 84, 91, 78, 48, 35};
        ship.fillPolygon(wingX, wingY, 11);

        ship.setColor(new Color(40, 190, 225));
        ship.drawLine(48, 42, 12, 72);
        ship.drawLine(72, 42, 108, 72);

        // Wide central body.
        ship.setColor(new Color(225, 230, 235));
        int[] bodyX = {60, 43, 36, 39, 47, 60, 73, 81, 84, 77};
        int[] bodyY = {4, 29, 69, 100, 119, 126, 119, 100, 69, 29};
        ship.fillPolygon(bodyX, bodyY, 10);

        ship.setColor(new Color(75, 125, 155));
        ship.drawPolygon(bodyX, bodyY, 10);

        // Blue central armor.
        ship.setColor(new Color(90, 175, 205));
        int[] armorX = {60, 47, 47, 60, 73, 73};
        int[] armorY = {15, 45, 87, 105, 87, 45};
        ship.fillPolygon(armorX, armorY, 6);

        // Cockpit.
        ship.setColor(new Color(5, 65, 105));
        ship.fillOval(44, 35, 32, 39);

        ship.setColor(new Color(50, 225, 255));
        ship.fillOval(49, 40, 22, 27);

        ship.setColor(Color.WHITE);
        ship.drawLine(52, 43, 62, 52);

        // Shuttle engines.
        ship.setColor(new Color(35, 55, 75));
        ship.fillRect(27, 88, 17, 24);
        ship.fillRect(76, 88, 17, 24);

        ship.setColor(new Color(0, 180, 255));
        ship.fillOval(29, 105, 13, 19);
        ship.fillOval(78, 105, 13, 19);

        ship.setColor(Color.WHITE);
        ship.fillOval(33, 109, 5, 10);
        ship.fillOval(82, 109, 5, 10);

        // Wing lights.
        ship.setColor(new Color(50, 240, 255));
        ship.fillOval(10, 69, 9, 9);
        ship.fillOval(101, 69, 9, 9);

        setImage(ship);
    }

    // ==========================================
    // MARK III - HEAVY ASSAULT
    // Large, heavily armored red warship.
    // ==========================================
    private void drawMarkIII()
    {
        GreenfootImage ship = new GreenfootImage(140, 140);

        // Large armored wings.
        ship.setColor(new Color(75, 25, 35));
        int[] wingX = {65, 4, 2, 20, 30, 48, 70, 92, 110, 120, 138, 136, 75};
        int[] wingY = {36, 49, 95, 116, 90, 102, 91, 102, 90, 116, 95, 49, 36};
        ship.fillPolygon(wingX, wingY, 13);

        ship.setColor(new Color(190, 45, 50));
        ship.drawLine(65, 43, 12, 70);
        ship.drawLine(75, 43, 128, 70);

        // Heavy central hull.
        ship.setColor(new Color(65, 65, 75));
        int[] bodyX = {70, 48, 39, 35, 43, 54, 70, 86, 97, 105, 101, 92};
        int[] bodyY = {3, 25, 56, 91, 119, 132, 137, 132, 119, 91, 56, 25};
        ship.fillPolygon(bodyX, bodyY, 12);

        ship.setColor(new Color(175, 55, 60));
        ship.drawPolygon(bodyX, bodyY, 12);

        // Armor plates.
        ship.setColor(new Color(125, 130, 140));
        int[] armorX = {70, 52, 49, 70, 91, 88};
        int[] armorY = {13, 44, 93, 115, 93, 44};
        ship.fillPolygon(armorX, armorY, 6);

        // Large cockpit.
        ship.setColor(new Color(90, 5, 15));
        ship.fillOval(50, 36, 40, 45);

        ship.setColor(new Color(255, 55, 65));
        ship.fillOval(57, 42, 27, 31);

        ship.setColor(new Color(255, 200, 180));
        ship.drawLine(61, 45, 74, 56);

        // Heavy weapon ports.
        ship.setColor(new Color(30, 30, 40));
        ship.fillOval(12, 69, 22, 22);
        ship.fillOval(106, 69, 22, 22);

        ship.setColor(new Color(255, 80, 35));
        ship.fillOval(17, 74, 12, 12);
        ship.fillOval(111, 74, 12, 12);

        // Four engine sections.
        ship.setColor(new Color(35, 30, 40));
        ship.fillRect(35, 103, 18, 22);
        ship.fillRect(87, 103, 18, 22);

        ship.setColor(new Color(255, 80, 20));
        ship.fillOval(37, 116, 14, 18);
        ship.fillOval(89, 116, 14, 18);

        ship.setColor(new Color(255, 210, 90));
        ship.fillOval(41, 120, 6, 9);
        ship.fillOval(93, 120, 6, 9);

        setImage(ship);
    }

    // ==========================================
    // MARK IV - STEALTH FIGHTER
    // Narrow, angular black-and-purple design.
    // ==========================================
    private void drawMarkIV()
    {
        GreenfootImage ship = new GreenfootImage(120, 130);

        // Sharp stealth wings.
        ship.setColor(new Color(28, 25, 48));
        int[] wingX = {55, 4, 20, 34, 48, 60, 72, 86, 100, 116, 65};
        int[] wingY = {32, 75, 69, 94, 82, 105, 82, 94, 69, 75, 32};
        ship.fillPolygon(wingX, wingY, 11);

        ship.setColor(new Color(135, 65, 220));
        ship.drawLine(55, 38, 13, 73);
        ship.drawLine(65, 38, 107, 73);

        // Narrow central hull.
        ship.setColor(new Color(35, 35, 55));
        int[] bodyX = {60, 48, 43, 49, 53, 60, 67, 71, 77, 72};
        int[] bodyY = {2, 31, 72, 101, 116, 128, 116, 101, 72, 31};
        ship.fillPolygon(bodyX, bodyY, 10);

        ship.setColor(new Color(115, 65, 180));
        ship.drawPolygon(bodyX, bodyY, 10);

        // Purple armor strips.
        ship.setColor(new Color(90, 55, 135));
        int[] armorX = {60, 52, 54, 60, 66, 68};
        int[] armorY = {12, 45, 87, 109, 87, 45};
        ship.fillPolygon(armorX, armorY, 6);

        // Dark purple cockpit.
        ship.setColor(new Color(25, 5, 55));
        ship.fillOval(46, 35, 28, 38);

        ship.setColor(new Color(190, 80, 255));
        ship.fillOval(51, 40, 18, 25);

        ship.setColor(Color.WHITE);
        ship.drawLine(54, 43, 62, 51);

        // Stealth wing lights.
        ship.setColor(new Color(190, 65, 255));
        ship.fillOval(17, 71, 10, 8);
        ship.fillOval(93, 71, 10, 8);

        // Twin engines.
        ship.setColor(new Color(20, 15, 35));
        ship.fillRect(39, 98, 15, 20);
        ship.fillRect(66, 98, 15, 20);

        ship.setColor(new Color(160, 45, 255));
        ship.fillOval(40, 111, 13, 17);
        ship.fillOval(67, 111, 13, 17);

        ship.setColor(new Color(225, 175, 255));
        ship.fillOval(44, 115, 5, 9);
        ship.fillOval(71, 115, 5, 9);

        setImage(ship);
    }

    // ==========================================
    // MARK V - ADVANCED STARFIGHTER
    // Sleek gold-and-cyan advanced spacecraft.
    // ==========================================
    private void drawMarkV()
    {
        GreenfootImage ship = new GreenfootImage(140, 140);

        // Extended swept-back wings.
        ship.setColor(new Color(125, 95, 30));
        int[] wingX = {65, 2, 14, 35, 50, 70, 90, 105, 126, 138, 75};
        int[] wingY = {35, 57, 91, 79, 95, 83, 95, 79, 91, 57, 35};
        ship.fillPolygon(wingX, wingY, 11);

        ship.setColor(new Color(255, 205, 65));
        ship.drawLine(65, 42, 12, 62);
        ship.drawLine(75, 42, 128, 62);

        // Sleek central hull.
        ship.setColor(new Color(170, 155, 110));
        int[] bodyX = {70, 53, 45, 49, 57, 70, 83, 91, 95, 87};
        int[] bodyY = {1, 27, 68, 101, 120, 136, 120, 101, 68, 27};
        ship.fillPolygon(bodyX, bodyY, 10);

        ship.setColor(new Color(255, 215, 95));
        ship.drawPolygon(bodyX, bodyY, 10);

        // Gold armor plating.
        ship.setColor(new Color(225, 185, 75));
        int[] armorX = {70, 59, 59, 70, 81, 81};
        int[] armorY = {12, 42, 92, 116, 92, 42};
        ship.fillPolygon(armorX, armorY, 6);

        // Advanced cyan cockpit.
        ship.setColor(new Color(5, 70, 100));
        ship.fillOval(51, 34, 38, 43);

        ship.setColor(new Color(20, 220, 255));
        ship.fillOval(57, 40, 26, 29);

        ship.setColor(Color.WHITE);
        ship.drawLine(61, 43, 73, 55);

        // Advanced wing energy lights.
        ship.setColor(new Color(30, 240, 255));
        ship.fillOval(17, 64, 12, 12);
        ship.fillOval(111, 64, 12, 12);

        // Three advanced engines.
        ship.setColor(new Color(35, 45, 65));
        ship.fillRect(44, 103, 17, 24);
        ship.fillRect(79, 103, 17, 24);
        ship.fillRect(62, 112, 17, 20);

        ship.setColor(new Color(0, 190, 255));
        ship.fillOval(46, 119, 13, 17);
        ship.fillOval(81, 119, 13, 17);
        ship.fillOval(64, 125, 13, 13);

        ship.setColor(new Color(170, 250, 255));
        ship.fillOval(50, 123, 5, 9);
        ship.fillOval(85, 123, 5, 9);
        ship.fillOval(68, 128, 5, 7);

        setImage(ship);
    }

    // ==========================================
    // MAIN GAME LOOP
    // ==========================================
    public void act()
    {
        if (health <= 0)
        {
            destroySpaceship();
            return;
        }

        updateInvulnerability();
        updateShieldRecharge();

        moveSpaceship();
        shootLaser();
    }

    // ==========================================
    // ENERGY SHIELD RECHARGE
    // ==========================================
    private void updateShieldRecharge()
    {
        if (shieldRechargeTimer > 0)
            shieldRechargeTimer--;
    }

    public boolean isShieldReady()
    {
        return shieldLevel > 0 && shieldRechargeTimer <= 0;
    }

    public int getShieldLevel()
    {
        return shieldLevel;
    }

    // ==========================================
    // SPACESHIP DESTRUCTION
    // ==========================================
    private void destroySpaceship()
    {
        if (destructionStarted || getWorld() == null)
            return;

        destructionStarted = true;

        // ==========================================
        // REQUIREMENT: SOUND EFFECT
        // Plays once when the player's spaceship
        // is destroyed.
        // ==========================================
        Greenfoot.playSound("explosion.mp3");

        World currentWorld = getWorld();

        currentWorld.addObject(
            new Explosion(), getX(), getY());

        currentWorld.removeObject(this);
    }

    // ==========================================
    // DAMAGE PROTECTION
    // ==========================================
    private void updateInvulnerability()
    {
        if (invulnerabilityTimer > 0)
        {
            invulnerabilityTimer--;

            isVisible = !isVisible;
            getImage().setTransparency(isVisible ? 255 : 90);
        }
        else
        {
            getImage().setTransparency(255);
            isVisible = true;
        }
    }

    // ==========================================
    // REQUIREMENT: EVENT HANDLING
    // Keyboard input controls spaceship movement.
    // ==========================================
    private void moveSpaceship()
    {
        if (Greenfoot.isKeyDown("left") ||
            Greenfoot.isKeyDown("a"))
            setLocation(getX() - speed, getY());

        if (Greenfoot.isKeyDown("right") ||
            Greenfoot.isKeyDown("d"))
            setLocation(getX() + speed, getY());

        if (Greenfoot.isKeyDown("up") ||
            Greenfoot.isKeyDown("w"))
            setLocation(getX(), getY() - speed);

        if (Greenfoot.isKeyDown("down") ||
            Greenfoot.isKeyDown("s"))
            setLocation(getX(), getY() + speed);

        int x = Math.max(
            50, Math.min(getWorld().getWidth() - 50, getX()));

        int y = Math.max(
            60, Math.min(getWorld().getHeight() - 60, getY()));

        setLocation(x, y);
    }

    // ==========================================
    // WEAPON SYSTEM
    // ==========================================
    private void shootLaser()
    {
        if (shootingCooldown > 0)
            shootingCooldown--;

        if (Greenfoot.isKeyDown("space") &&
            shootingCooldown == 0)
        {
            fireWeapon();
            shootingCooldown = maximumShootingCooldown;
        }
    }

    private void fireWeapon()
    {
        World world = getWorld();

        if (world == null)
            return;

        // ==========================================
        // REQUIREMENT: SOUND EFFECT
        // Plays the laser sound whenever the player
        // fires, regardless of the equipped weapon.
        // ==========================================
        Greenfoot.playSound("laser.mp3");

        if (equippedWeapon == UpgradeManager.STANDARD_LASER)
        {
            world.addObject(
                new Laser(0, -10, projectileDamage,
                    UpgradeManager.STANDARD_LASER),
                getX(), getY() - 55
            );
        }
        else if (equippedWeapon == UpgradeManager.DUAL_CANNONS)
        {
            world.addObject(
                new Laser(0, -10, projectileDamage,
                    UpgradeManager.DUAL_CANNONS),
                getX() - 20, getY() - 45
            );

            world.addObject(
                new Laser(0, -10, projectileDamage,
                    UpgradeManager.DUAL_CANNONS),
                getX() + 20, getY() - 45
            );
        }
        else if (equippedWeapon == UpgradeManager.TRIPLE_SPREAD)
        {
            world.addObject(
                new Laser(-4, -9, projectileDamage,
                    UpgradeManager.TRIPLE_SPREAD),
                getX() - 15, getY() - 45
            );

            world.addObject(
                new Laser(0, -10, projectileDamage,
                    UpgradeManager.TRIPLE_SPREAD),
                getX(), getY() - 55
            );

            world.addObject(
                new Laser(4, -9, projectileDamage,
                    UpgradeManager.TRIPLE_SPREAD),
                getX() + 15, getY() - 45
            );
        }
        else if (equippedWeapon == UpgradeManager.RAPID_PULSE)
        {
            world.addObject(
                new Laser(0, -12, projectileDamage,
                    UpgradeManager.RAPID_PULSE),
                getX(), getY() - 55
            );
        }
        else if (equippedWeapon == UpgradeManager.PLASMA_CANNON)
        {
            world.addObject(
                new Laser(0, -7, projectileDamage,
                    UpgradeManager.PLASMA_CANNON),
                getX(), getY() - 55
            );
        }
    }

    // ==========================================
    // PLAYER HEALTH AND ENERGY SHIELD
    // ==========================================
    public void takeDamage()
    {
        if (health <= 0 || invulnerabilityTimer > 0)
            return;

        if (isShieldReady())
        {
            shieldRechargeTimer =
                750 - (shieldLevel * 150);
        }
        else
        {
            health--;
        }

        invulnerabilityTimer = INVULNERABILITY_DURATION;
    }

    public int getHealth()
    {
        return health;
    }

    public int getMaxHealth()
    {
        return maxHealth;
    }

    public boolean isDestroyed()
    {
        return health <= 0;
    }
}