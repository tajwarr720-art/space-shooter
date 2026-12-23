
import greenfoot.*;

public class GameWorld extends World
{
    // ==========================================
    // REQUIREMENT: INHERITANCE
    // GameWorld inherits from Greenfoot's World class.
    // ==========================================

    private int spawnTimer = 0;
    private int score = 0;

    // ==========================================
    // SCORE-BASED WAVE SYSTEM
    // Every 2,000 points increases the wave.
    // Waves control enemy difficulty only.
    // ==========================================

    private int currentWave = 1;
    private int nextWaveScore = 2000;

    private int waveNotificationTimer = 0;

    // ==========================================
    // BOSS PROGRESSION
    // Boss 1: 10,000 points.
    // Boss 2: 50,000 points.
    // Boss 3: 100,000 points.
    // Later Bosses: every additional 50,000 points.
    // ==========================================

    private int nextBossScore = 10000;
    private int bossEncounterCount = 0;

    private boolean bossTransitionStarted = false;
    private boolean bossFightActive = false;

    // Controls the Game Over transition.
    private boolean gameOverPending = false;
    private int gameOverTimer = 0;

    private SpaceBackground spaceBackground;
    private HealthDisplay healthDisplay;

    public GameWorld()
    {
        super(960, 720, 1);

        // Load saved coins and permanent upgrades.
        CoinManager.loadCoins();
        UpgradeManager.loadUpgrades();

        spaceBackground = new SpaceBackground();
        addObject(spaceBackground, 480, 360);

        // Create the player's spaceship.
        Spaceship spaceship = new Spaceship();
        addObject(spaceship, 480, 620);

        // Create the combined player HUD.
        healthDisplay = new HealthDisplay(spaceship);
        addObject(healthDisplay, 160, 75);

        healthDisplay.setCoins(CoinManager.getRunCoins());
        healthDisplay.setScore(score);

        showText("WAVE 1", 480, 360);
        waveNotificationTimer = 90;
    }

    public void act()
    {
        // ==========================================
        // REQUIREMENT: EVENT HANDLING
        // Detects the player's pause key.
        // ==========================================

        if (!gameOverPending && "p".equalsIgnoreCase(Greenfoot.getKey()))
        {
            Greenfoot.setWorld(new PauseMenu(this));
            return;
        }

        updateCoinDisplay();

        // Handle the Game Over transition.
        if (gameOverPending)
        {
            gameOverTimer--;

            if (gameOverTimer <= 0)
            {
                Greenfoot.setWorld(new GameOver(score, currentWave));
            }

            return;
        }

        // Check whether the player has been destroyed.
        if (getObjects(Spaceship.class).isEmpty())
        {
            startGameOver();
            return;
        }

        // ==========================================
        // SCORE-BASED WAVE PROGRESSION
        // Waves advance automatically every 2,000 points.
        // The wave stops advancing at a Boss milestone
        // until that Boss has been defeated.
        // ==========================================

        updateWaveProgress();

        // ==========================================
        // BOSS ENCOUNTER CHECK
        // Bosses begin immediately when their score
        // milestone is reached.
        // ==========================================

        if (!bossFightActive && !bossTransitionStarted)
        {
            if (score >= nextBossScore)
            {
                startBossEncounter();
            }
        }

        // Pause regular gameplay during hyperspace.
        if (bossTransitionStarted)
        {
            handleBossTransition();
            return;
        }

        // During the Boss fight, wait for the Boss to be defeated.
        if (bossFightActive)
        {
            checkBossDefeated();
            return;
        }

        // ==========================================
        // WAVE ANNOUNCEMENT
        // Gameplay continues during the announcement.
        // ==========================================

        if (waveNotificationTimer > 0)
        {
            waveNotificationTimer--;

            if (waveNotificationTimer == 0)
            {
                showText("", 480, 360);
            }
        }

        // ==========================================
        // ENEMY SPAWNING
        // Enemies spawn continuously during gameplay.
        // ==========================================

        spawnTimer++;

        if (spawnTimer >= getSpawnInterval())
        {
            spawnEnemy();
            spawnTimer = 0;
        }
    }

    // ==========================================
    // WAVE PROGRESSION
    // Each 2,000 points advances the difficulty.
    // ==========================================

    private void updateWaveProgress()
    {
        while (score >= nextWaveScore
            && nextWaveScore < nextBossScore)
        {
            currentWave++;

            nextWaveScore += 2000;

            // Display the new wave.
            showText("WAVE " + currentWave, 480, 360);

            waveNotificationTimer = 90;
        }
    }

    // ==========================================
    // COIN DISPLAY
    // Updates the combined HUD when run coins change.
    // ==========================================

    private void updateCoinDisplay()
    {
        if (healthDisplay != null)
        {
            healthDisplay.setCoins(CoinManager.getRunCoins());
        }
    }

    // ==========================================
    // SPAWN FREQUENCY
    // Enemies spawn more frequently as waves increase.
    // Minimum interval is 20 frames.
    // ==========================================

    private int getSpawnInterval()
    {
        if (currentWave <= 5)
        {
            return 55 - ((currentWave - 1) * 4);
        }
        else if (currentWave <= 10)
        {
            return 38 - ((currentWave - 5) * 3);
        }
        else
        {
            return Math.max(
                20,
                23 - ((currentWave - 10) * 1)
            );
        }
    }

    // ==========================================
    // WAVE MOVEMENT DIFFICULTY
    // Difficulty increases gradually every 5 waves.
    // ==========================================

    private void applyWaveDifficulty(Enemy enemy)
    {
        int difficultySteps = (currentWave - 1) / 5;

        // General downward movement:
        // Increases by 5% every 5 waves.
        // Maximum increase is 30%.
        double downwardMultiplier = Math.min(
            1.30,
            1.0 + (difficultySteps * 0.05)
        );

        // Fast UFOs receive smaller increases.
        // Maximum increase is 15%.
        if (enemy instanceof FastUFO)
        {
            downwardMultiplier = Math.min(
                1.15,
                1.0 + (difficultySteps * 0.03)
            );
        }

        enemy.setWaveSpeedMultiplier(downwardMultiplier);

        // Zigzag and Fighter UFOs receive small
        // horizontal movement increases.
        // Maximum increase is 15%.
        double horizontalMultiplier = Math.min(
            1.15,
            1.0 + (difficultySteps * 0.03)
        );

        if (enemy instanceof ZigzagUFO)
        {
            ((ZigzagUFO)enemy).setHorizontalWaveMultiplier(
                horizontalMultiplier
            );
        }

        if (enemy instanceof FighterUFO)
        {
            ((FighterUFO)enemy).setHorizontalWaveMultiplier(
                horizontalMultiplier
            );
        }
    }

    // ==========================================
    // GAME OVER
    // Stops gameplay after the spaceship is destroyed.
    // ==========================================

    private void startGameOver()
    {
        gameOverPending = true;
        gameOverTimer = 30;

        removeObjects(getObjects(Enemy.class));
        removeObjects(getObjects(BossUFO.class));
        removeObjects(getObjects(EnemyLaser.class));
        removeObjects(getObjects(BossProjectile.class));
    }

    // ==========================================
    // BOSS ENCOUNTER
    // Starts the hyperspace transition and prepares
    // the Boss battle.
    // ==========================================

    private void startBossEncounter()
    {
        bossTransitionStarted = true;
        spawnTimer = 0;

        // Increase the encounter count.
        // BossUFO uses this to configure its difficulty.
        bossEncounterCount++;

        // Remove any remaining regular enemies.
        removeObjects(getObjects(Enemy.class));

        removeObjects(getObjects(EnemyLaser.class));
        removeObjects(getObjects(BossProjectile.class));

        // Display the Boss notification and play its warning sound.
        // This sound plays once every time a Boss encounter begins.
        showText("BOSS INCOMING!", 480, 40);
        Greenfoot.playSound("warning.mp3");

        spaceBackground.startHyperspaceTransition();
    }

    // Waits for hyperspace to finish before spawning the Boss.
    private void handleBossTransition()
    {
        if (!spaceBackground.isHyperspaceActive()
            && spaceBackground.isAlienTerritoryActive())
        {
            BossUFO boss = new BossUFO();
            addObject(boss, 480, 130);

            bossTransitionStarted = false;
            bossFightActive = true;

            showText("BOSS BATTLE!", 480, 40);
        }
    }

    // ==========================================
    // BOSS DEFEAT
    // Normal gameplay resumes after the Boss is defeated.
    // ==========================================

    private void checkBossDefeated()
    {
        if (getObjects(BossUFO.class).isEmpty())
        {
            bossFightActive = false;

            removeObjects(getObjects(BossProjectile.class));
            removeObjects(getObjects(EnemyLaser.class));

            spaceBackground.returnToNormalSpace();

            // Prepare the next Boss score milestone.
            nextBossScore = 50000 * bossEncounterCount;

            if (bossEncounterCount == 1)
            {
                // First Boss defeated:
                // Resume normal gameplay at Wave 6.
                currentWave = 6;

                // The next wave begins at 12,000 points.
                nextWaveScore = 12000;
            }
            else
            {
                // Later Bosses:
                // Resume wave progression after the
                // score milestone of the defeated Boss.
                nextWaveScore = nextBossScore + 2000;
            }

            spawnTimer = 0;

            waveNotificationTimer = 90;
            showText("WAVE " + currentWave, 480, 360);

            showText("", 480, 40);
        }
    }

    // ==========================================
    // ENEMY SPAWNING
    // 15% chance for a Bonus UFO.
    // Previously unlocked enemies remain available.
    // ==========================================

    private void spawnEnemy()
    {
        int randomX = Greenfoot.getRandomNumber(getWidth() - 100) + 50;

        int bonusChance = Greenfoot.getRandomNumber(100);

        Enemy enemy;

        // 15% chance to spawn a Bonus UFO.
        if (bonusChance < 15)
        {
            enemy = new BonusUFO();
        }
        else if (score >= 2000)
        {
            int choice = Greenfoot.getRandomNumber(5);

            if (choice == 0)
                enemy = new ScoutUFO();
            else if (choice == 1)
                enemy = new ZigzagUFO();
            else if (choice == 2)
                enemy = new FastUFO();
            else if (choice == 3)
                enemy = new FighterUFO();
            else
                enemy = new TankUFO();
        }
        else if (score >= 1500)
        {
            int choice = Greenfoot.getRandomNumber(4);

            if (choice == 0)
                enemy = new ScoutUFO();
            else if (choice == 1)
                enemy = new ZigzagUFO();
            else if (choice == 2)
                enemy = new FastUFO();
            else
                enemy = new FighterUFO();
        }
        else if (score >= 1000)
        {
            int choice = Greenfoot.getRandomNumber(3);

            if (choice == 0)
                enemy = new ScoutUFO();
            else if (choice == 1)
                enemy = new ZigzagUFO();
            else
                enemy = new FastUFO();
        }
        else if (score >= 500)
        {
            if (Greenfoot.getRandomNumber(2) == 0)
                enemy = new ScoutUFO();
            else
                enemy = new ZigzagUFO();
        }
        else
        {
            enemy = new ScoutUFO();
        }

        // Apply movement difficulty based on the current wave.
        applyWaveDifficulty(enemy);

        // Add the enemy to the world.
        addObject(enemy, randomX, 40);
    }

    // ==========================================
    // SCORE SYSTEM
    // ==========================================

    public void addScore(int points)
    {
        score += points;

        if (healthDisplay != null)
        {
            healthDisplay.setScore(score);
        }
    }

    public int getScore()
    {
        return score;
    }

    // Current wave getter.
    // Used by the Pause Menu and Game Over screen.
    public int getCurrentWave()
    {
        return currentWave;
    }

    // Boss encounter count getter.
    // Used for progressive Boss difficulty.
    public int getBossEncounterCount()
    {
        return bossEncounterCount;
    }
}
