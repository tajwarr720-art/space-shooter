
import greenfoot.*;

public class PauseMenu extends World
{
    // Keeps a reference to the original game.
    // This allows the player to resume without losing progress.
    private GameWorld previousGame;

    // Button boundaries for mouse-click detection.
    private int resumeX1 = 330;
    private int resumeX2 = 630;
    private int resumeY1 = 375;
    private int resumeY2 = 430;

    private int restartX1 = 330;
    private int restartX2 = 630;
    private int restartY1 = 450;
    private int restartY2 = 505;

    private int menuX1 = 330;
    private int menuX2 = 630;
    private int menuY1 = 525;
    private int menuY2 = 580;

    public PauseMenu(GameWorld game)
    {
        super(960, 720, 1);

        // Store the existing game instead of creating a new one.
        previousGame = game;

        drawPauseScreen();
    }

    // Draws the pause menu.
    private void drawPauseScreen()
    {
        GreenfootImage background = getBackground();

        // Dark space background.
        background.setColor(new Color(5, 8, 20));
        background.fill();

        // Decorative stars.
        for (int i = 0; i < 110; i++)
        {
            int x = Greenfoot.getRandomNumber(960);
            int y = Greenfoot.getRandomNumber(720);

            background.setColor(new Color(150, 160, 190));
            background.fillOval(x, y, 2, 2);
        }

        // Main menu panel.
        background.setColor(new Color(25, 29, 45));
        background.fillRect(230, 110, 500, 540);

        // Crimson panel border.
        background.setColor(new Color(180, 35, 60));
        background.drawRect(230, 110, 500, 540);
        background.drawRect(235, 115, 490, 530);

        // Pause heading.
        drawCenteredText(background, "GAME PAUSED",
            480, 175, 46, new Color(255, 205, 80));

        // Subtitle.
        drawCenteredText(background, "YOUR MISSION IS ON HOLD",
            480, 225, 19, Color.WHITE);

        // Display the current wave.
        drawCenteredText(background,
            "WAVE: " + previousGame.getCurrentWave(),
            480, 275, 24, new Color(255, 205, 80));

        // Display current game information.
        drawCenteredText(background,
            "SCORE: " + previousGame.getScore(),
            480, 315, 20, new Color(180, 195, 220));

        drawCenteredText(background,
            "COINS: " + CoinManager.getRunCoins(),
            480, 345, 20, new Color(255, 205, 80));

        // Draw the three menu buttons.
        drawButton(background, "RESUME GAME",
            resumeX1, resumeY1,
            resumeX2 - resumeX1, resumeY2 - resumeY1);

        drawButton(background, "RESTART GAME",
            restartX1, restartY1,
            restartX2 - restartX1, restartY2 - restartY1);

        drawButton(background, "MAIN MENU",
            menuX1, menuY1,
            menuX2 - menuX1, menuY2 - menuY1);

        // Instructions at the bottom.
        drawCenteredText(background, "PRESS P TO RESUME",
            480, 620, 17, new Color(170, 180, 205));
    }

    // Draws centered text using a chosen font size and color.
    private void drawCenteredText(GreenfootImage image,
        String message, int x, int y, int fontSize, Color color)
    {
        GreenfootImage textImage =
            new GreenfootImage(message, fontSize, color,
                               new Color(25, 29, 45, 0));

        image.drawImage(textImage,
            x - textImage.getWidth() / 2,
            y - textImage.getHeight() / 2);
    }

    // Draws a menu button.
    private void drawButton(GreenfootImage image,
        String label, int x, int y, int width, int height)
    {
        image.setColor(new Color(45, 55, 78));
        image.fillRect(x, y, width, height);

        image.setColor(new Color(210, 50, 75));
        image.drawRect(x, y, width, height);

        drawCenteredText(image, label,
            x + width / 2, y + height / 2,
            23, Color.WHITE);
    }

    // Handles keyboard and mouse input.
    public void act()
    {
        // Press P to return to the existing game.
        String key = Greenfoot.getKey();

        if ("p".equalsIgnoreCase(key))
        {
            Greenfoot.setWorld(previousGame);
            return;
        }

        if (Greenfoot.mouseClicked(null))
        {
            MouseInfo mouse = Greenfoot.getMouseInfo();

            if (mouse == null)
                return;

            int x = mouse.getX();
            int y = mouse.getY();

            // Resume the existing game.
            if (x >= resumeX1 && x <= resumeX2
                && y >= resumeY1 && y <= resumeY2)
            {
                Greenfoot.playSound("button.mp3");
                Greenfoot.setWorld(previousGame);
            }

            // Restart with a completely new game.
            else if (x >= restartX1 && x <= restartX2
                && y >= restartY1 && y <= restartY2)
            {
                Greenfoot.playSound("button.mp3");
                Greenfoot.setWorld(new GameWorld());
            }

            // Return to the title screen.
            else if (x >= menuX1 && x <= menuX2
                && y >= menuY1 && y <= menuY2)
            {
                Greenfoot.playSound("button.mp3");
                Greenfoot.setWorld(new MainMenu());
            }
        }
    }
}
