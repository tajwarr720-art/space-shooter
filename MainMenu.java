
import greenfoot.*;

// ==========================================
// REQUIREMENT: INHERITANCE
// MainMenu inherits from Greenfoot's World class.
// ==========================================
public class MainMenu extends World
{
    public MainMenu()
    {
        super(960, 720, 1);

        // Starts the shared looping menu soundtrack.
        MenuMusic.play();
    }

    // ==========================================
    // REQUIREMENT: EVENT HANDLING
    // Detects mouse clicks on the menu buttons.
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

                // START GAME button.
                if (x >= 290 && x <= 670 &&
                    y >= 340 && y <= 410)
                {
                    Greenfoot.playSound("button.mp3");

                    // Stops menu music before gameplay begins.
                    MenuMusic.stop();

                    Greenfoot.setWorld(new GameWorld());
                }

                // TUTORIAL button.
                else if (x >= 290 && x <= 670 &&
                         y >= 425 && y <= 495)
                {
                    Greenfoot.playSound("button.mp3");
                    Greenfoot.setWorld(new Tutorial());
                }

                // UPGRADES button.
                else if (x >= 290 && x <= 670 &&
                         y >= 510 && y <= 580)
                {
                    Greenfoot.playSound("button.mp3");
                    Greenfoot.setWorld(new UpgradeShop());
                }
            }
        }
    }
}
