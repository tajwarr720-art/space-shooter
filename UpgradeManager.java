
import java.io.*;

// ==========================================
// UPGRADE MANAGER
// Stores permanent player upgrades, unlocked
// weapons, and spaceship model selections.
// ==========================================
public class UpgradeManager
{
    // Performance upgrades have 5 levels.
    private static final int MAX_ENGINE_LEVEL = 5;
    private static final int MAX_FIRE_RATE_LEVEL = 5;
    private static final int MAX_DAMAGE_LEVEL = 5;
    private static final int MAX_ARMOR_LEVEL = 3;
    private static final int MAX_SHIELD_LEVEL = 3;
    private static final int MAX_RECOVERY_LEVEL = 3;
    private static final int MAX_LASER_VELOCITY_LEVEL = 5;
    private static final int MAX_CRITICAL_STRIKE_LEVEL = 5;

    public static final int STANDARD_LASER = 0;
    public static final int DUAL_CANNONS = 1;
    public static final int TRIPLE_SPREAD = 2;
    public static final int RAPID_PULSE = 3;
    public static final int PLASMA_CANNON = 4;

    private static final int TOTAL_WEAPONS = 5;
    private static final String FILE_NAME = "upgrades.txt";

    private static int engineLevel = 0;
    private static int fireRateLevel = 0;
    private static int damageLevel = 0;
    private static int armorLevel = 0;
    private static int shieldLevel = 0;
    private static int recoveryLevel = 0;

    private static int laserVelocityLevel = 0;
    private static int criticalStrikeLevel = 0;

    private static boolean[] unlockedWeapons =
        new boolean[TOTAL_WEAPONS];

    private static int equippedWeapon = STANDARD_LASER;

    // Five spaceship model unlocks.
    private static boolean markIIUnlocked = false;
    private static boolean markIIIUnlocked = false;
    private static boolean markIVUnlocked = false;
    private static boolean markVUnlocked = false;

    private static int equippedShip = 1;

    // Resets all upgrades to their default values.
    private static void resetDefaults()
    {
        engineLevel = 0;
        fireRateLevel = 0;
        damageLevel = 0;
        armorLevel = 0;
        shieldLevel = 0;
        recoveryLevel = 0;

        laserVelocityLevel = 0;
        criticalStrikeLevel = 0;

        unlockedWeapons = new boolean[TOTAL_WEAPONS];
        unlockedWeapons[STANDARD_LASER] = true;

        equippedWeapon = STANDARD_LASER;

        markIIUnlocked = false;
        markIIIUnlocked = false;
        markIVUnlocked = false;
        markVUnlocked = false;

        equippedShip = 1;
    }

    // ==========================================
    // SAVE FILE LOADING
    // Loads existing upgrades and new upgrades.
    // ==========================================
    public static void loadUpgrades()
    {
        resetDefaults();

        File file = new File(FILE_NAME);

        if (!file.exists())
            return;

        // ==========================================
        // REQUIREMENT: EXCEPTION HANDLING
        // Handles file-reading errors and invalid
        // numerical data in the upgrade save file.
        // ==========================================
        try (BufferedReader reader =
             new BufferedReader(new FileReader(file)))
        {
            // Original saved values.
            engineLevel = Integer.parseInt(reader.readLine());
            fireRateLevel = Integer.parseInt(reader.readLine());
            armorLevel = Integer.parseInt(reader.readLine());

            markIIUnlocked =
                Boolean.parseBoolean(reader.readLine());

            markIIIUnlocked =
                Boolean.parseBoolean(reader.readLine());

            equippedShip = Integer.parseInt(reader.readLine());

            // Existing additional upgrades.
            damageLevel = readIntOrDefault(reader, 0);
            shieldLevel = readIntOrDefault(reader, 0);
            recoveryLevel = readIntOrDefault(reader, 0);

            // Weapon ownership.
            for (int i = 0; i < TOTAL_WEAPONS; i++)
            {
                unlockedWeapons[i] =
                    readBooleanOrDefault(
                        reader, i == STANDARD_LASER);
            }

            equippedWeapon = readIntOrDefault(
                reader, STANDARD_LASER);

            laserVelocityLevel =
                readIntOrDefault(reader, 0);

            criticalStrikeLevel =
                readIntOrDefault(reader, 0);

            // New ship unlocks are appended to the save file.
            markIVUnlocked =
                readBooleanOrDefault(reader, false);

            markVUnlocked =
                readBooleanOrDefault(reader, false);

            unlockedWeapons[STANDARD_LASER] = true;

            // Keep upgrade levels within their limits.
            engineLevel = clamp(engineLevel, MAX_ENGINE_LEVEL);
            fireRateLevel = clamp(
                fireRateLevel, MAX_FIRE_RATE_LEVEL);
            damageLevel = clamp(damageLevel, MAX_DAMAGE_LEVEL);
            armorLevel = clamp(armorLevel, MAX_ARMOR_LEVEL);
            shieldLevel = clamp(shieldLevel, MAX_SHIELD_LEVEL);
            recoveryLevel = clamp(
                recoveryLevel, MAX_RECOVERY_LEVEL);

            laserVelocityLevel = clamp(
                laserVelocityLevel, MAX_LASER_VELOCITY_LEVEL);

            criticalStrikeLevel = clamp(
                criticalStrikeLevel, MAX_CRITICAL_STRIKE_LEVEL);

            // Validate the equipped spaceship.
            if (equippedShip < 1 || equippedShip > 5)
                equippedShip = 1;

            if (!isShipUnlocked(equippedShip))
                equippedShip = 1;

            // Validate the equipped weapon.
            if (equippedWeapon < 0 ||
                equippedWeapon >= TOTAL_WEAPONS ||
                !unlockedWeapons[equippedWeapon])
            {
                equippedWeapon = STANDARD_LASER;
            }
        }
        catch (IOException e)
        {
            System.out.println(
                "Could not load upgrades: " + e.getMessage());

            resetDefaults();
        }
        catch (NumberFormatException e)
        {
            System.out.println("Invalid upgrade save data.");

            resetDefaults();
        }
    }

    // ==========================================
    // REQUIREMENT: EXCEPTION HANDLING
    // Declares IOException so file-reading errors
    // can be handled by the calling method.
    // ==========================================
    private static int readIntOrDefault(
        BufferedReader reader, int defaultValue)
        throws IOException
    {
        String value = reader.readLine();

        if (value == null)
            return defaultValue;

        return Integer.parseInt(value);
    }

    private static boolean readBooleanOrDefault(
        BufferedReader reader, boolean defaultValue)
        throws IOException
    {
        String value = reader.readLine();

        if (value == null)
            return defaultValue;

        return Boolean.parseBoolean(value);
    }

    private static int clamp(int level, int maximum)
    {
        return Math.max(0, Math.min(maximum, level));
    }

    // ==========================================
    // SAVE FILE
    // Saves all permanent upgrade progress.
    // ==========================================
    public static void saveUpgrades()
    {
        // ==========================================
        // REQUIREMENT: EXCEPTION HANDLING
        // Handles errors that occur while saving
        // permanent upgrade progress to the file.
        // ==========================================
        try (PrintWriter writer =
             new PrintWriter(new FileWriter(FILE_NAME)))
        {
            writer.println(engineLevel);
            writer.println(fireRateLevel);
            writer.println(armorLevel);
            writer.println(markIIUnlocked);
            writer.println(markIIIUnlocked);
            writer.println(equippedShip);

            writer.println(damageLevel);
            writer.println(shieldLevel);
            writer.println(recoveryLevel);

            for (int i = 0; i < TOTAL_WEAPONS; i++)
                writer.println(unlockedWeapons[i]);

            writer.println(equippedWeapon);

            writer.println(laserVelocityLevel);
            writer.println(criticalStrikeLevel);

            // Save the additional ship unlocks.
            writer.println(markIVUnlocked);
            writer.println(markVUnlocked);
        }
        catch (IOException e)
        {
            System.out.println(
                "Could not save upgrades: " + e.getMessage());
        }
    }

    // ==========================================
    // ENGINE BOOST
    // ==========================================
    public static int getEngineLevel()
    {
        return engineLevel;
    }

    public static boolean upgradeEngine()
    {
        if (engineLevel >= MAX_ENGINE_LEVEL) return false;

        engineLevel++;
        saveUpgrades();
        return true;
    }

    // ==========================================
    // FIRE RATE
    // ==========================================
    public static int getFireRateLevel()
    {
        return fireRateLevel;
    }

    public static boolean upgradeFireRate()
    {
        if (fireRateLevel >= MAX_FIRE_RATE_LEVEL) return false;

        fireRateLevel++;
        saveUpgrades();
        return true;
    }

    public static int getWeaponLevel()
    {
        return getFireRateLevel();
    }

    public static boolean upgradeWeapons()
    {
        return upgradeFireRate();
    }

    // ==========================================
    // WEAPON DAMAGE
    // ==========================================
    public static int getDamageLevel()
    {
        return damageLevel;
    }

    public static boolean upgradeDamage()
    {
        if (damageLevel >= MAX_DAMAGE_LEVEL) return false;

        damageLevel++;
        saveUpgrades();
        return true;
    }

    // ==========================================
    // HULL REINFORCEMENT
    // ==========================================
    public static int getArmorLevel()
    {
        return armorLevel;
    }

    public static boolean upgradeArmor()
    {
        if (armorLevel >= MAX_ARMOR_LEVEL) return false;

        armorLevel++;
        saveUpgrades();
        return true;
    }

    // ==========================================
    // ENERGY SHIELD
    // ==========================================
    public static int getShieldLevel()
    {
        return shieldLevel;
    }

    public static boolean upgradeShield()
    {
        if (shieldLevel >= MAX_SHIELD_LEVEL) return false;

        shieldLevel++;
        saveUpgrades();
        return true;
    }

    // ==========================================
    // EMERGENCY RECOVERY
    // ==========================================
    public static int getRecoveryLevel()
    {
        return recoveryLevel;
    }

    public static boolean upgradeRecovery()
    {
        if (recoveryLevel >= MAX_RECOVERY_LEVEL) return false;

        recoveryLevel++;
        saveUpgrades();
        return true;
    }

    // ==========================================
    // LASER VELOCITY
    // ==========================================
    public static int getLaserVelocityLevel()
    {
        return laserVelocityLevel;
    }

    public static boolean upgradeLaserVelocity()
    {
        if (laserVelocityLevel >= MAX_LASER_VELOCITY_LEVEL)
            return false;

        laserVelocityLevel++;
        saveUpgrades();
        return true;
    }

    // ==========================================
    // CRITICAL STRIKE
    // ==========================================
    public static int getCriticalStrikeLevel()
    {
        return criticalStrikeLevel;
    }

    public static boolean upgradeCriticalStrike()
    {
        if (criticalStrikeLevel >= MAX_CRITICAL_STRIKE_LEVEL)
            return false;

        criticalStrikeLevel++;
        saveUpgrades();
        return true;
    }

    // ==========================================
    // WEAPON UNLOCKS AND EQUIPPING
    // ==========================================
    public static boolean isWeaponUnlocked(int weapon)
    {
        if (weapon < 0 || weapon >= TOTAL_WEAPONS)
            return false;

        return unlockedWeapons[weapon];
    }

    public static boolean unlockWeapon(int weapon)
    {
        if (weapon < 0 || weapon >= TOTAL_WEAPONS)
            return false;

        if (unlockedWeapons[weapon])
            return false;

        unlockedWeapons[weapon] = true;
        saveUpgrades();
        return true;
    }

    public static int getEquippedWeapon()
    {
        return equippedWeapon;
    }

    public static boolean equipWeapon(int weapon)
    {
        if (weapon < 0 || weapon >= TOTAL_WEAPONS)
            return false;

        if (!unlockedWeapons[weapon])
            return false;

        equippedWeapon = weapon;
        saveUpgrades();
        return true;
    }

    public static String getWeaponName(int weapon)
    {
        if (weapon == STANDARD_LASER) return "Standard Laser";
        if (weapon == DUAL_CANNONS) return "Dual Cannons";
        if (weapon == TRIPLE_SPREAD) return "Triple Spread";
        if (weapon == RAPID_PULSE) return "Rapid Pulse";
        if (weapon == PLASMA_CANNON) return "Plasma Cannon";

        return "Unknown Weapon";
    }

    // ==========================================
    // SPACESHIP MODELS
    // ==========================================

    // Checks whether a particular ship is unlocked.
    public static boolean isShipUnlocked(int model)
    {
        if (model == 1) return true;
        if (model == 2) return markIIUnlocked;
        if (model == 3) return markIIIUnlocked;
        if (model == 4) return markIVUnlocked;
        if (model == 5) return markVUnlocked;

        return false;
    }

    // Unlocks a spaceship model.
    public static boolean unlockShip(int model)
    {
        if (model < 2 || model > 5)
            return false;

        if (isShipUnlocked(model))
            return false;

        if (model == 2) markIIUnlocked = true;
        if (model == 3) markIIIUnlocked = true;
        if (model == 4) markIVUnlocked = true;
        if (model == 5) markVUnlocked = true;

        saveUpgrades();
        return true;
    }

    public static boolean isMarkIIUnlocked()
    {
        return markIIUnlocked;
    }

    public static boolean isMarkIIIUnlocked()
    {
        return markIIIUnlocked;
    }

    public static boolean isMarkIVUnlocked()
    {
        return markIVUnlocked;
    }

    public static boolean isMarkVUnlocked()
    {
        return markVUnlocked;
    }

    public static int getEquippedShip()
    {
        return equippedShip;
    }

    // Keeps compatibility with existing shop methods.
    public static void unlockMarkII()
    {
        unlockShip(2);
    }

    public static void unlockMarkIII()
    {
        unlockShip(3);
    }

    public static void unlockMarkIV()
    {
        unlockShip(4);
    }

    public static void unlockMarkV()
    {
        unlockShip(5);
    }

    public static boolean equipShip(int model)
    {
        if (!isShipUnlocked(model))
            return false;

        equippedShip = model;
        saveUpgrades();
        return true;
    }
}
