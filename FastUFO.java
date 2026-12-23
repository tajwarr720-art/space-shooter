
import greenfoot.*;

// REQUIREMENT: INHERITANCE
// FastUFO inherits the health, damage, and scoring system from Enemy.
public class FastUFO extends Enemy
{
    public FastUFO()
    {
        // Speed: 4, Health: 1, Points: 300
        super(4, 1, 300);

        // Awards 25 coins when the player destroys this UFO.
        coinReward = 25;

        drawUFO();
    }

    // Draws a distinctive orange and red fast-moving UFO.
    private void drawUFO()
    {
        GreenfootImage image = new GreenfootImage(65, 55);

        // Main orange UFO body.
        image.setColor(new Color(255, 130, 30));
        image.fillOval(5, 18, 55, 25);

        // Dark outline.
        image.setColor(Color.DARK_GRAY);
        image.drawOval(5, 18, 55, 25);

        // Red cockpit.
        image.setColor(new Color(220, 40, 40));
        image.fillOval(20, 3, 25, 25);

        // Yellow glowing lights.
        image.setColor(Color.YELLOW);
        image.fillOval(12, 29, 7, 7);
        image.fillOval(29, 34, 7, 7);
        image.fillOval(46, 29, 7, 7);

        // Small rear thrusters.
        image.setColor(Color.ORANGE);
        image.fillOval(15, 43, 8, 8);
        image.fillOval(42, 43, 8, 8);

        setImage(image);
    }
}
