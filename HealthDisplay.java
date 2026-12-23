
import greenfoot.*;

public class HealthDisplay extends Actor
{
    private Spaceship player;

    private int score = 0;
    private int coins = 0;

    // Fixed HUD dimensions.
    private final int HUD_WIDTH = 300;
    private final int HUD_HEIGHT = 130;

    public HealthDisplay(Spaceship player)
    {
        this.player = player;
        updateDisplay();
    }

    public void act()
    {
        updateDisplay();
    }

    // Updates the score shown in the HUD.
    public void setScore(int newScore)
    {
        score = newScore;
        updateDisplay();
    }

    // Updates the coins shown in the HUD.
    public void setCoins(int newCoins)
    {
        coins = newCoins;
        updateDisplay();
    }

    // ==========================================
    // COMBINED HUD
    // Score, Coins, and Health all share the
    // exact same left alignment.
    // ==========================================
    private void updateDisplay()
    {
        GreenfootImage image =
            new GreenfootImage(HUD_WIDTH, HUD_HEIGHT);

        image.setColor(Color.WHITE);
        image.setFont(new Font("Arial", true, false, 22));

        // SCORE
        image.drawString("Score: " + score, 0, 24);

        // COINS
        image.drawString("Coins: " + coins, 0, 57);

        // HEALTH
        int health = player.getHealth();

        int numberOfHearts =
            3 + UpgradeManager.getArmorLevel();

        for (int i = 0; i < numberOfHearts; i++)
        {
            int x = i * 32;
            int heartHealth = health - (i * 2);

            if (heartHealth >= 2)
                drawHeart(image, x, 2);
            else if (heartHealth == 1)
                drawHeart(image, x, 1);
            else
                drawHeart(image, x, 0);
        }

        setImage(image);
    }

    // Draws a full, half, or empty heart.
    private void drawHeart(
        GreenfootImage image, int x, int health)
    {
        // Dark heart background.
        image.setColor(new Color(75, 75, 85));

        image.fillOval(x + 2, 72, 16, 16);
        image.fillOval(x + 12, 72, 16, 16);

        int[] heartX = {x, x + 30, x + 15};
        int[] heartY = {82, 82, 101};

        image.fillPolygon(heartX, heartY, 3);

        // Remaining red health.
        if (health > 0)
        {
            image.setColor(new Color(255, 40, 65));

            image.fillOval(x + 2, 72, 16, 16);

            int[] leftX = {x, x + 16, x + 15};
            int[] leftY = {82, 82, 101};

            image.fillPolygon(leftX, leftY, 3);

            // Draw the right half for a full heart.
            if (health == 2)
            {
                image.fillOval(x + 12, 72, 16, 16);

                int[] rightX = {x + 16, x + 30, x + 15};
                int[] rightY = {82, 82, 101};

                image.fillPolygon(rightX, rightY, 3);
            }
        }
    }
}
