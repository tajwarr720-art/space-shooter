
import greenfoot.*;

// ==========================================
// REQUIREMENT: INHERITANCE
// Tutorial inherits from Greenfoot's World class.
// ==========================================
public class Tutorial extends World
{
    // ==========================================
    // INTERFACE COLORS
    // ==========================================

    private Color backgroundColor =
        new Color(5, 12, 30);

    private Color panelColor =
        new Color(13, 27, 51);

    private Color blue =
        new Color(75, 195, 255);

    private Color red =
        new Color(255, 100, 125);

    private Color gold =
        new Color(255, 195, 85);

    private Color green =
        new Color(100, 225, 165);

    private Color mutedText =
        new Color(175, 200, 225);

    public Tutorial()
    {
        super(960, 720, 1);

        drawBackground();
        drawTitle();

        drawControlsPanel();
        drawEnemiesPanel();
        drawBossPanel();
        drawUpgradesPanel();

        drawFooter();
        drawNavigationButtons();
    }

    // ==========================================
    // BACKGROUND
    // Creates a dark space environment.
    // ==========================================
    private void drawBackground()
    {
        GreenfootImage bg =
            new GreenfootImage(getWidth(), getHeight());

        bg.setColor(backgroundColor);
        bg.fill();

        // Draw stars throughout the background.
        for (int i = 0; i < 150; i++)
        {
            int x = Greenfoot.getRandomNumber(getWidth());
            int y = Greenfoot.getRandomNumber(getHeight());

            int size = Greenfoot.getRandomNumber(3) + 1;

            bg.setColor(new Color(150, 190, 255));
            bg.fillOval(x, y, size, size);
        }

        setBackground(bg);
    }

    // ==========================================
    // TITLE
    // ==========================================
    private void drawTitle()
    {
        drawCenteredText(
            "MISSION BRIEFING",
            480, 35, 40, blue
        );

        drawCenteredText(
            "SPACE DEFENSE COMMAND  |  PILOT TRAINING",
            480, 91, 17, Color.WHITE
        );

        // Decorative divider.
        GreenfootImage bg = getBackground();

        bg.setColor(new Color(40, 105, 160));
        bg.fillRect(170, 125, 620, 2);

        bg.setColor(blue);
        bg.fillRect(420, 123, 120, 4);
    }

    // ==========================================
    // GENERAL PANEL DRAWING
    // Creates a consistent panel design.
    // ==========================================
    private void drawPanel(
        int x,
        int y,
        int width,
        int height,
        Color accent
    )
    {
        GreenfootImage bg = getBackground();

        // Panel background.
        bg.setColor(panelColor);
        bg.fillRect(x, y, width, height);

        // Panel border.
        bg.setColor(new Color(45, 70, 105));
        bg.drawRect(x, y, width, height);

        // Colored left accent.
        bg.setColor(accent);
        bg.fillRect(x, y, 5, height);

        // Header divider.
        bg.setColor(new Color(45, 70, 105));
        bg.fillRect(x + 20, y + 48, width - 40, 1);
    }

    // ==========================================
    // SECTION 01: CONTROLS
    // ==========================================
    private void drawControlsPanel()
    {
        drawPanel(45, 150, 425, 195, blue);

        drawTextAt(
            "01  |  SHIP CONTROLS",
            70, 166, 23, blue
        );

        // WASD keyboard layout.
        drawKey("W", 155, 220);
        drawKey("A", 110, 260);
        drawKey("S", 155, 260);
        drawKey("D", 200, 260);

        drawTextAt(
            "MOVEMENT",
            270, 220, 17, Color.WHITE
        );

        drawTextAt(
            "Use WASD to move",
            270, 247, 15, mutedText
        );

        drawTextAt(
            "your spaceship.",
            270, 268, 15, mutedText
        );

        // Spacebar.
        drawKey("SPACEBAR", 85, 305, 140, 27);

        drawTextAt(
            "Fire lasers at enemies.",
            245, 310, 15, gold
        );
    }

    // ==========================================
    // SECTION 02: ENEMIES
    // ==========================================
    private void drawEnemiesPanel()
    {
        drawPanel(490, 150, 425, 195, red);

        drawTextAt(
            "02  |  ENEMY INTEL",
            515, 166, 23, red
        );

        drawTextAt(
            "Destroy incoming UFOs before they",
            515, 220, 16, Color.WHITE
        );

        drawTextAt(
            "reach the bottom of the screen.",
            515, 243, 16, Color.WHITE
        );

        drawTextAt(
            "Different enemies have different",
            515, 275, 16, mutedText
        );

        drawTextAt(
            "speeds, movement patterns, and health.",
            515, 298, 16, mutedText
        );

        drawTextAt(
            "Avoid enemy lasers and collisions!",
            515, 322, 15, gold
        );
    }

    // ==========================================
    // SECTION 03: BOSS BATTLES
    // ==========================================
    private void drawBossPanel()
    {
        drawPanel(45, 365, 425, 195, gold);

        drawTextAt(
            "03  |  BOSS BATTLES",
            70, 381, 23, gold
        );

        drawTextAt(
            "Your first Boss appears at 10,000 points.",
            70, 432, 15, Color.WHITE
        );

        drawTextAt(
            "After that, Bosses appear every",
            70, 458, 15, mutedText
        );

        drawTextAt(
            "50,000 points: 50K, 100K, 150K, and beyond.",
            70, 480, 14, mutedText
        );

        drawTextAt(
            "Each encounter brings a stronger Boss.",
            70, 510, 15, gold
        );

        drawTextAt(
            "Destroy deployed drones to resume the fight.",
            70, 533, 14, Color.WHITE
        );
    }

    // ==========================================
    // SECTION 04: WAVES AND UPGRADES
    // ==========================================
    private void drawUpgradesPanel()
    {
        drawPanel(490, 365, 425, 195, green);

        drawTextAt(
            "04  |  WAVES & UPGRADES",
            515, 381, 23, green
        );

        drawTextAt(
            "A new wave begins every 2,000 points.",
            515, 432, 16, Color.WHITE
        );

        drawTextAt(
            "Enemies become tougher as waves progress.",
            515, 460, 15, mutedText
        );

        drawTextAt(
            "Defeated enemies reward points and coins.",
            515, 490, 15, Color.WHITE
        );

        drawTextAt(
            "Spend coins in the Upgrade Shop to",
            515, 518, 15, mutedText
        );

        drawTextAt(
            "improve your spaceship.",
            515, 540, 15, mutedText
        );
    }

    // ==========================================
    // FOOTER
    // ==========================================
    private void drawFooter()
    {
        drawCenteredText(
            "SURVIVE. FIGHT. DEFEND.",
            480, 580, 23, blue
        );

        drawCenteredText(
            "Your mission begins when you are ready.",
            480, 610, 15, mutedText
        );
    }

    // ==========================================
    // NAVIGATION BUTTONS
    // ==========================================
    private void drawNavigationButtons()
    {
        GreenfootImage bg = getBackground();

        // Back to Main Menu.
        bg.setColor(new Color(20, 42, 72));
        bg.fillRect(245, 650, 200, 45);

        bg.setColor(blue);
        bg.drawRect(245, 650, 200, 45);

        drawCenteredText(
            "BACK TO MENU",
            345, 663, 17, Color.WHITE
        );

        // Start Mission.
        bg.setColor(new Color(18, 60, 55));
        bg.fillRect(515, 650, 200, 45);

        bg.setColor(green);
        bg.drawRect(515, 650, 200, 45);

        drawCenteredText(
            "START MISSION",
            615, 663, 17, green
        );
    }

    // ==========================================
    // KEY DRAWING
    // ==========================================
    private void drawKey(String key, int x, int y)
    {
        drawKey(key, x, y, 40, 35);
    }

    private void drawKey(
        String key,
        int x,
        int y,
        int width,
        int height
    )
    {
        GreenfootImage bg = getBackground();

        bg.setColor(new Color(25, 50, 85));
        bg.fillRect(x, y, width, height);

        bg.setColor(blue);
        bg.drawRect(x, y, width, height);

        drawCenteredText(
            key,
            x + width / 2,
            y + (height - 18) / 2,
            15,
            Color.WHITE
        );
    }

    // ==========================================
    // CENTERED TEXT
    // ==========================================
    private void drawCenteredText(
        String message,
        int centerX,
        int y,
        int fontSize,
        Color color
    )
    {
        GreenfootImage text = new GreenfootImage(
            message,
            fontSize,
            color,
            new Color(0, 0, 0, 0)
        );

        getBackground().drawImage(
            text,
            centerX - text.getWidth() / 2,
            y
        );
    }

    // ==========================================
    // LEFT-ALIGNED TEXT
    // ==========================================
    private void drawTextAt(
        String message,
        int x,
        int y,
        int fontSize,
        Color color
    )
    {
        GreenfootImage text = new GreenfootImage(
            message,
            fontSize,
            color,
            new Color(0, 0, 0, 0)
        );

        getBackground().drawImage(text, x, y);
    }

    // ==========================================
    // REQUIREMENT: EVENT HANDLING
    // Handles navigation button clicks.
    // ==========================================
    public void act()
    {
        if (Greenfoot.mouseClicked(null))
        {
            MouseInfo mouse = Greenfoot.getMouseInfo();

            if (mouse != null)
            {
                int x = mouse.getX();
                int y = mouse.getY();

                // Back to Main Menu.
                if (x >= 245 && x <= 445 &&
                    y >= 650 && y <= 695)
                {
                    Greenfoot.playSound("button.mp3");
                    Greenfoot.setWorld(new MainMenu());
                }

                // Start Mission.
                else if (x >= 515 && x <= 715 &&
                         y >= 650 && y <= 695)
                {
                    Greenfoot.playSound("button.mp3");
                    Greenfoot.setWorld(new GameWorld());
                }
            }
        }
    }
}
