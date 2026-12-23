
import greenfoot.*;

public class ScoutUFO extends Enemy
{
    // ==========================================
    // REQUIREMENT: INHERITANCE
    // ScoutUFO inherits health, speed, points,
    // and movement behavior from Enemy.
    // ==========================================

    public ScoutUFO()
    {
        // Speed = 2, Health = 1, Points = 100.
        super(2, 1, 100);

        // Award 15 coins when this UFO is destroyed.
        coinReward = 15;

        drawUFO();
    }

    // Draws the appearance of the Scout UFO.
    private void drawUFO()
    {
        GreenfootImage ufo = new GreenfootImage(70, 45);

        // Dark metallic outer body.
        ufo.setColor(new Color(65, 75, 100));
        ufo.fillOval(5, 12, 60, 25);

        // Main silver saucer.
        ufo.setColor(new Color(160, 175, 195));
        ufo.fillOval(10, 10, 50, 23);

        // Dark underside.
        ufo.setColor(new Color(55, 65, 85));
        ufo.fillOval(17, 22, 36, 12);

        // Blue glowing cockpit.
        ufo.setColor(new Color(30, 150, 230));
        ufo.fillOval(24, 2, 22, 23);

        // Bright cockpit reflection.
        ufo.setColor(new Color(160, 225, 255));
        ufo.fillOval(29, 6, 8, 7);

        // Red lights around the saucer.
        ufo.setColor(Color.RED);
        ufo.fillOval(13, 27, 6, 5);
        ufo.fillOval(31, 29, 6, 5);
        ufo.fillOval(50, 27, 6, 5);

        setImage(ufo);
    }

    public void act()
    {
        // Use the movement inherited from Enemy.
        super.act();
    }
}
