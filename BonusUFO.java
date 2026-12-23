
import greenfoot.*;

// BonusUFO is a special enemy with a unique appearance.
// It inherits movement, health, damage, and scoring from Enemy.
public class BonusUFO extends Enemy
{
    private Color bonusColor;
    private String bonusName;

    // Select a random color using the agreed probabilities.
    public BonusUFO()
    {
        this(Greenfoot.getRandomNumber(100));
    }

    // The selected roll determines the UFO's color, points, and coins.
    private BonusUFO(int roll)
    {
        super(3, 1, getBonusPoints(roll));

        // Assign the coin reward based on the selected color.
        coinReward = getBonusCoins(roll);

        if (roll < 50)
        {
            bonusColor = new Color(255, 40, 40);
            bonusName = "Red";
        }
        else if (roll < 70)
        {
            bonusColor = new Color(40, 220, 90);
            bonusName = "Green";
        }
        else if (roll < 85)
        {
            bonusColor = new Color(255, 220, 20);
            bonusName = "Yellow";
        }
        else if (roll < 95)
        {
            bonusColor = new Color(170, 50, 255);
            bonusName = "Purple";
        }
        else
        {
            bonusColor = new Color(30, 180, 255);
            bonusName = "Blue";
        }

        drawBonusUFO();
    }

    // Assigns more points to rarer colors.
    private static int getBonusPoints(int roll)
    {
        if (roll < 50)
            return 600;
        else if (roll < 70)
            return 700;
        else if (roll < 85)
            return 800;
        else if (roll < 95)
            return 900;
        else
            return 1000;
    }

    // Assigns more coins to rarer bonus UFO colors.
    private static int getBonusCoins(int roll)
    {
        if (roll < 50)
            return 50;
        else if (roll < 70)
            return 65;
        else if (roll < 85)
            return 80;
        else if (roll < 95)
            return 100;
        else
            return 150;
    }

    // Draws a special diamond-shaped UFO.
    private void drawBonusUFO()
    {
        GreenfootImage image = new GreenfootImage(90, 65);

        // Outer dark armor.
        image.setColor(new Color(25, 25, 40));
        image.fillPolygon(
            new int[] {45, 80, 89, 72, 45, 18, 1, 10},
            new int[] {2, 20, 38, 50, 63, 50, 38, 20},
            8
        );

        // Main colored body.
        image.setColor(bonusColor);
        image.fillOval(12, 17, 66, 35);

        // Upper cockpit.
        image.setColor(new Color(35, 45, 65));
        image.fillOval(29, 5, 32, 30);

        image.setColor(bonusColor);
        image.fillOval(34, 9, 22, 21);

        // Bright cockpit highlight.
        image.setColor(Color.WHITE);
        image.fillOval(40, 12, 8, 8);

        // Central energy core.
        image.setColor(new Color(255, 255, 255));
        image.fillOval(39, 35, 12, 12);

        // Colored energy lights.
        image.setColor(bonusColor);
        image.fillOval(18, 35, 9, 9);
        image.fillOval(63, 35, 9, 9);

        // Wing details.
        image.setColor(Color.WHITE);
        image.drawLine(12, 27, 29, 35);
        image.drawLine(78, 27, 61, 35);

        // Bottom engine glow.
        image.setColor(bonusColor);
        image.fillOval(35, 52, 20, 9);

        image.setColor(Color.WHITE);
        image.fillOval(41, 54, 8, 4);

        setImage(image);
    }

    public String getBonusName()
    {
        return bonusName;
    }
}
