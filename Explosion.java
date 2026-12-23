
import greenfoot.*;

public class Explosion extends Actor
{
    // ==========================================
    // REQUIREMENT: INHERITANCE
    // Explosion inherits from Greenfoot's Actor class.
    // ==========================================

    // Stores the images used for the animation.
    private GreenfootImage[] frames = new GreenfootImage[8];

    // Tracks the current animation frame.
    private int currentFrame = 0;

    // Controls animation speed.
    private int animationTimer = 0;
    private final int FRAME_DELAY = 3;

    public Explosion()
    {
        createExplosionFrames();

        // Display the first frame.
        setImage(frames[0]);
    }

    // ==========================================
    // EXPLOSION ANIMATION
    // Creates eight images showing an expanding
    // explosion with flames and flying sparks.
    // ==========================================
    private void createExplosionFrames()
    {
        for (int i = 0; i < frames.length; i++)
        {
            GreenfootImage frame = new GreenfootImage(70, 70);

            // Explosion grows with each frame.
            int size = 12 + (i * 7);

            int center = 35;
            int x = center - size / 2;
            int y = center - size / 2;

            // Outer red explosion.
            frame.setColor(Color.RED);
            frame.fillOval(x, y, size, size);

            // Orange flames inside.
            int orangeSize = size * 3 / 4;

            frame.setColor(Color.ORANGE);
            frame.fillOval(
                center - orangeSize / 2,
                center - orangeSize / 2,
                orangeSize,
                orangeSize
            );

            // Bright yellow center.
            int yellowSize = size / 2;

            frame.setColor(Color.YELLOW);
            frame.fillOval(
                center - yellowSize / 2,
                center - yellowSize / 2,
                yellowSize,
                yellowSize
            );

            // White center becomes smaller as the
            // explosion expands.
            if (i < 4)
            {
                frame.setColor(Color.WHITE);
                frame.fillOval(
                    center - 5,
                    center - 5,
                    10 - i,
                    10 - i
                );
            }

            // Draw sparks flying outward.
            frame.setColor(Color.YELLOW);

            frame.drawLine(35, 5 - i, 35, 15 - i);
            frame.drawLine(35, 55 + i, 35, 65 + i);

            frame.drawLine(5 - i, 35, 15 - i, 35);
            frame.drawLine(55 + i, 35, 65 + i, 35);

            frame.drawLine(12 - i, 12 - i, 20, 20);
            frame.drawLine(58 + i, 12 - i, 50, 20);

            frame.drawLine(12 - i, 58 + i, 20, 50);
            frame.drawLine(58 + i, 58 + i, 50, 50);

            frames[i] = frame;
        }
    }

    // ==========================================
    // REQUIREMENT: EVENT/ANIMATION UPDATE
    // The act method advances the animation over
    // time while the game is running.
    // ==========================================
    public void act()
    {
        animationTimer++;

        if (animationTimer >= FRAME_DELAY)
        {
            animationTimer = 0;
            currentFrame++;

            // Remove the explosion after its final frame.
            if (currentFrame >= frames.length)
            {
                getWorld().removeObject(this);
                return;
            }

            setImage(frames[currentFrame]);
        }
    }
}
