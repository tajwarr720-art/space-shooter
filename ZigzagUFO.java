
import greenfoot.*;

// REQUIREMENT: INHERITANCE
// ZigzagUFO inherits the health, score, and damage system from Enemy.
public class ZigzagUFO extends Enemy
{
    // Controls how far the UFO moves horizontally.
    private int horizontalSpeed = 3;

    // Separate multiplier for horizontal zigzag movement.
    // It remains unchanged until GameWorld applies wave scaling.
    private double horizontalWaveMultiplier = 1.0;

    // 1 means moving right; -1 means moving left.
    private int direction = 1;

    // ==========================================
    // WAVE DIFFICULTY
    // Adjusts horizontal movement separately from
    // downward movement so zigzag increases stay small.
    // ==========================================

    public void setHorizontalWaveMultiplier(double multiplier)
    {
        if (multiplier < 1.0)
        {
            horizontalWaveMultiplier = 1.0;
        }
        else
        {
            horizontalWaveMultiplier = multiplier;
        }
    }

    // REQUIREMENT: POLYMORPHISM
    // This method overrides Enemy's movement method.
    // Unlike a Scout UFO, this enemy moves diagonally in a zigzag pattern.
    @Override
    public void moveEnemy()
    {
        // Calculate horizontal movement separately.
        int adjustedHorizontalSpeed =
            Math.max(1, (int)Math.round(horizontalSpeed * horizontalWaveMultiplier));

        // Move sideways and downward using their separate speed settings.
        setLocation(
            getX() + (adjustedHorizontalSpeed * direction),
            getY() + getWaveAdjustedSpeed()
        );

        // Reverse direction when reaching either screen edge.
        if (getX() >= getWorld().getWidth() - 35)
        {
            direction = -1;
        }
        else if (getX() <= 35)
        {
            direction = 1;
        }
    }

    public ZigzagUFO()
    {
        // Speed 2, health 1, reward 200 points.
        super(2, 1, 200);

        // Award 20 coins when this UFO is destroyed.
        coinReward = 20;

        drawUFO();
    }

    // Draws the Zigzag UFO using Greenfoot shapes.
    private void drawUFO()
    {
        GreenfootImage image = new GreenfootImage(70, 50);

        // Main metallic UFO body.
        image.setColor(new Color(100, 120, 150));
        image.fillOval(5, 15, 60, 25);

        // Dark outline.
        image.setColor(Color.DARK_GRAY);
        image.drawOval(5, 15, 60, 25);

        // Blue glass dome.
        image.setColor(new Color(50, 180, 255));
        image.fillOval(20, 3, 30, 25);

        // Glowing red lights.
        image.setColor(Color.RED);
        image.fillOval(12, 32, 8, 7);
        image.fillOval(31, 35, 8, 7);
        image.fillOval(50, 32, 8, 7);

        setImage(image);
    }
}
