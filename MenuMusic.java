
import greenfoot.*;

public class MenuMusic
{
    private static GreenfootSound music;

    public static void play()
    {
        // Create a fresh sound instance if needed.
        if (music == null)
        {
            music = new GreenfootSound("Future.wav");
        }

        if (!music.isPlaying())
        {
            music.playLoop();
        }
    }

    public static void stop()
    {
        if (music != null)
        {
            music.stop();

            // Release the old sound instance.
            music = null;
        }
    }
}
