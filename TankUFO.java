
import greenfoot.*;

// REQUIREMENT: INHERITANCE
// TankUFO inherits movement, health, and scoring from Enemy.
public class TankUFO extends Enemy
{
    // Maximum health of the Tank UFO.
    private final int maxHealth = 10;

    public TankUFO()
    {
        // Speed: 1, Health: 10, Points: 500
        super(1, 10, 500);

        drawUFO();
    }

    // REQUIREMENT: POLYMORPHISM
    // Overrides the inherited damage method so the health bar
    // updates whenever the Tank UFO takes damage.
    @Override
    public void takeDamage(int damage)
    {
        super.takeDamage(damage);

        // Only redraw if the Tank is still alive.
        if (getWorld() != null)
        {
            drawUFO();
        }
    }

    // Draws the Tank UFO and its health bar.
    private void drawUFO()
    {
        GreenfootImage image = new GreenfootImage(100, 90);

        // ==========================================
        // HEALTH BAR
        // ==========================================

        int barWidth = 60;
        int barHeight = 8;
        int barX = 20;
        int barY = 3;

        // Dark background of the health bar.
        image.setColor(Color.BLACK);
        image.fillRect(barX, barY, barWidth, barHeight);

        // Calculate remaining health as a percentage.
        int healthWidth = (int)((double)health / maxHealth * barWidth);

        // Green health bar that shrinks when damaged.
        if (health > 0)
        {
            image.setColor(Color.GREEN);
            image.fillRect(barX, barY, healthWidth, barHeight);
        }

        // Outline around the health bar.
        image.setColor(Color.WHITE);
        image.drawRect(barX, barY, barWidth, barHeight);

        // ==========================================
        // TANK UFO DESIGN
        // ==========================================

        // Large armored outer body.
        image.setColor(new Color(105, 115, 130));
        image.fillOval(5, 40, 90, 40);

        // Metallic outline.
        image.setColor(Color.DARK_GRAY);
        image.drawOval(5, 40, 90, 40);

        // Upper armor plating.
        image.setColor(new Color(175, 185, 200));
        image.fillOval(15, 35, 70, 35);

        // Blue cockpit.
        image.setColor(new Color(35, 130, 210));
        image.fillOval(32, 20, 36, 32);

        // Cockpit reflection.
        image.setColor(new Color(180, 225, 255));
        image.fillOval(40, 25, 12, 8);

        // Armor plates.
        image.setColor(new Color(75, 85, 100));
        image.fillRect(15, 58, 15, 10);
        image.fillRect(70, 58, 15, 10);

        // Red warning lights.
        image.setColor(Color.RED);
        image.fillOval(20, 70, 9, 8);
        image.fillOval(45, 73, 9, 8);
        image.fillOval(72, 70, 9, 8);

        setImage(image);
    }
}
