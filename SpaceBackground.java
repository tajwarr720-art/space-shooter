
import greenfoot.*;

public class SpaceBackground extends Actor
{
    // REQUIREMENT: INHERITANCE
    // SpaceBackground inherits from Greenfoot's Actor class.

    private final int WIDTH = 960;
    private final int HEIGHT = 720;

    private final int STAR_COUNT = 120;

    private int[] starX = new int[STAR_COUNT];
    private int[] starY = new int[STAR_COUNT];
    private int[] starSpeed = new int[STAR_COUNT];
    private int[] starSize = new int[STAR_COUNT];

    private GreenfootImage baseBackground;

    // Controls the hyperspace transition and Boss battle background.
    private boolean hyperspaceActive = false;
    private boolean alienTerritoryActive = false;

    private int hyperspaceTimer = 0;

    // 150 frames = approximately 3 seconds at 50 FPS.
    private final int HYPERSPACE_DURATION = 150;

    public SpaceBackground()
    {
        baseBackground = new GreenfootImage(getImage());
        baseBackground.scale(WIDTH, HEIGHT);

        setImage(new GreenfootImage(baseBackground));

        // Initialize the moving stars.
        for (int i = 0; i < STAR_COUNT; i++)
        {
            starX[i] = Greenfoot.getRandomNumber(WIDTH);
            starY[i] = Greenfoot.getRandomNumber(HEIGHT);

            starSpeed[i] = Greenfoot.getRandomNumber(3) + 1;
            starSize[i] = Greenfoot.getRandomNumber(3) + 1;
        }
    }

    public void act()
    {
        moveStars();

        if (hyperspaceActive)
        {
            runHyperspace();
        }
        else if (alienTerritoryActive)
        {
            drawAlienSpace();
        }
        else
        {
            drawNormalSpace();
        }
    }

    // Moves stars through the background.
    private void moveStars()
    {
        for (int i = 0; i < STAR_COUNT; i++)
        {
            starY[i] += starSpeed[i];

            if (starY[i] > HEIGHT)
            {
                starY[i] = 0;
                starX[i] = Greenfoot.getRandomNumber(WIDTH);
            }
        }
    }

    // Draws the original space environment.
    private void drawNormalSpace()
    {
        GreenfootImage frame = new GreenfootImage(baseBackground);

        for (int i = 0; i < STAR_COUNT; i++)
        {
            if (starSize[i] == 1)
                frame.setColor(new Color(150, 175, 210));
            else if (starSize[i] == 2)
                frame.setColor(Color.WHITE);
            else
                frame.setColor(new Color(100, 190, 255));

            frame.fillOval(
                starX[i],
                starY[i],
                starSize[i],
                starSize[i]
            );
        }

        setImage(frame);
    }

    // ==========================================
    // ALIEN HYPERSPACE BATTLE BACKGROUND
    // Remains active throughout the Boss fight.
    // ==========================================

    private void drawAlienSpace()
    {
        GreenfootImage frame = new GreenfootImage(WIDTH, HEIGHT);

        // Deep black and purple space.
        frame.setColor(new Color(5, 2, 18));
        frame.fill();

        // Distant horizontal energy bands.
        frame.setColor(new Color(30, 5, 45));
        frame.fillRect(0, 130, WIDTH, 3);

        frame.setColor(new Color(55, 5, 35));
        frame.fillRect(0, 390, WIDTH, 4);

        frame.setColor(new Color(25, 5, 65));
        frame.fillRect(0, 570, WIDTH, 3);

        // Jagged alien energy streaks.
        frame.setColor(new Color(75, 8, 55));

        for (int i = 0; i < 12; i++)
        {
            int x = Greenfoot.getRandomNumber(WIDTH);
            int y = Greenfoot.getRandomNumber(HEIGHT);

            frame.drawLine(x, y, x + 35, y + 12);
            frame.drawLine(x + 35, y + 12, x + 65, y - 5);
        }

        // Bright purple and crimson stars.
        for (int i = 0; i < STAR_COUNT; i++)
        {
            if (i % 3 == 0)
                frame.setColor(new Color(220, 70, 150));
            else
                frame.setColor(new Color(155, 130, 220));

            frame.fillOval(
                starX[i],
                starY[i],
                starSize[i],
                starSize[i]
            );
        }

        // Fast-moving hyperspace streaks.
        for (int i = 0; i < 35; i++)
        {
            int x = Greenfoot.getRandomNumber(WIDTH);
            int y = Greenfoot.getRandomNumber(HEIGHT);

            frame.setColor(new Color(65, 35, 110));
            frame.drawLine(x, y, x + 25, y + 18);
        }

        setImage(frame);
    }

    // ==========================================
    // HYPERSPACE TRANSITION
    // Lasts approximately three seconds.
    // ==========================================

    public void startHyperspaceTransition()
    {
        hyperspaceActive = true;
        hyperspaceTimer = 0;
    }

    private void runHyperspace()
    {
        hyperspaceTimer++;

        GreenfootImage frame = new GreenfootImage(WIDTH, HEIGHT);

        frame.setColor(new Color(5, 5, 30));
        frame.fill();

        int centerX = WIDTH / 2;
        int centerY = HEIGHT / 2;

        // Expanding hyperspace light streaks.
        for (int i = 0; i < STAR_COUNT; i++)
        {
            int distance = 20 + (i * 9) + (hyperspaceTimer * 8);

            double angle = Math.atan2(
                starY[i] - centerY,
                starX[i] - centerX
            );

            int startX = centerX +
                (int)(Math.cos(angle) * distance);

            int startY = centerY +
                (int)(Math.sin(angle) * distance);

            int endX = centerX +
                (int)(Math.cos(angle) * (distance + 35));

            int endY = centerY +
                (int)(Math.sin(angle) * (distance + 35));

            frame.setColor(new Color(100, 180, 255));
            frame.drawLine(startX, startY, endX, endY);
        }

        // Bright hyperspace tunnel center.
        frame.setColor(new Color(30, 80, 180));
        frame.fillOval(centerX - 45, centerY - 45, 90, 90);

        frame.setColor(new Color(150, 210, 255));
        frame.fillOval(centerX - 18, centerY - 18, 36, 36);

        setImage(frame);

        // Enter alien hyperspace territory after three seconds.
        if (hyperspaceTimer >= HYPERSPACE_DURATION)
        {
            hyperspaceActive = false;
            hyperspaceTimer = 0;
            alienTerritoryActive = true;
        }
    }

    public boolean isHyperspaceActive()
    {
        return hyperspaceActive;
    }

    public boolean isAlienTerritoryActive()
    {
        return alienTerritoryActive;
    }

    // Returns to normal space after the Boss fight.
    public void returnToNormalSpace()
    {
        alienTerritoryActive = false;
        hyperspaceActive = false;
        hyperspaceTimer = 0;
    }
}
