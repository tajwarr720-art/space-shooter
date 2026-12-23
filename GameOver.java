
import greenfoot.*;

public class GameOver extends World
{
    private int finalScore;
    private int finalWave;
    private int highScore;
    private int coinsEarned;

    // Button boundaries for mouse-click detection.
    private int playAgainX1 = 330;
    private int playAgainX2 = 630;
    private int playAgainY1 = 570;
    private int playAgainY2 = 625;

    private int mainMenuX1 = 330;
    private int mainMenuX2 = 630;
    private int mainMenuY1 = 645;
    private int mainMenuY2 = 700;

    // Temporary compatibility constructor.
    public GameOver(int finalScore)
    {
        this(finalScore, 1);
    }

    public GameOver(int finalScore, int finalWave)
    {
        super(960, 720, 1);

        this.finalScore = finalScore;
        this.finalWave = finalWave;

        // Retrieve coins earned during this game run.
        coinsEarned = CoinManager.getRunCoins();

        // Update and retrieve the saved high score.
        highScore = HighScoreManager.updateHighScore(finalScore);
        
        // Play the Game Over sound effect.
        Greenfoot.playSound("Game_Over.mp3");

        drawGameOverScreen();
    }

    // Draws the complete Game Over menu.
    private void drawGameOverScreen()
    {
        GreenfootImage background = getBackground();

        // Dark space background.
        background.setColor(new Color(5, 8, 20));
        background.fill();

        // Decorative stars.
        for (int i = 0; i < 100; i++)
        {
            int x = Greenfoot.getRandomNumber(960);
            int y = Greenfoot.getRandomNumber(720);

            background.setColor(new Color(150, 160, 190));
            background.fillOval(x, y, 2, 2);
        }

        // Main menu panel.
        background.setColor(new Color(25, 29, 45));
        background.fillRect(230, 55, 500, 650);

        // Crimson panel border.
        background.setColor(new Color(180, 35, 60));
        background.drawRect(230, 55, 500, 650);
        background.drawRect(235, 60, 490, 640);

        // Game Over heading.
        drawCenteredText(background, "GAME OVER",
            480, 115, 46, new Color(255, 55, 75));

        // Final score.
        drawCenteredText(background, "FINAL SCORE",
            480, 185, 20, Color.WHITE);

        drawCenteredText(background, "" + finalScore,
            480, 220, 34, new Color(255, 205, 80));

        // High score.
        drawCenteredText(background, "HIGH SCORE",
            480, 275, 20, Color.WHITE);

        drawCenteredText(background, "" + highScore,
            480, 310, 30, new Color(255, 205, 80));

        // Final wave reached.
        drawCenteredText(background, "FINAL WAVE",
            480, 375, 20, Color.WHITE);

        drawCenteredText(background, "" + finalWave,
            480, 410, 30, new Color(255, 205, 80));

        // Coins earned during this run.
        drawCenteredText(background, "COINS EARNED",
            480, 475, 20, Color.WHITE);

        drawCenteredText(background, "" + coinsEarned,
            480, 510, 30, new Color(255, 205, 80));

        // Draw the two menu buttons.
        drawButton(background, "PLAY AGAIN",
            330, 570, 300, 55);

        drawButton(background, "MAIN MENU",
            330, 645, 300, 55);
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
            24, Color.WHITE);
    }

    // Handles mouse clicks on the Game Over menu.
    public void act()
    {
        if (Greenfoot.mouseClicked(null))
        {
            MouseInfo mouse = Greenfoot.getMouseInfo();

            if (mouse == null)
                return;

            int x = mouse.getX();
            int y = mouse.getY();

            // Start a fresh game.
            if (x >= playAgainX1 && x <= playAgainX2
                && y >= playAgainY1 && y <= playAgainY2)
            {
                Greenfoot.playSound("button.mp3");
                Greenfoot.setWorld(new GameWorld());
            }

            // Return to the main menu.
            else if (x >= mainMenuX1 && x <= mainMenuX2
                && y >= mainMenuY1 && y <= mainMenuY2)
            {
                Greenfoot.playSound("button.mp3");
                Greenfoot.setWorld(new MainMenu());
            }
        }
    }
}
