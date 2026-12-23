import java.io.*;

public class HighScoreManager
{
    // File used to permanently store the best score.
    private static final String FILE_NAME = "highscore.txt";

    // Reads the saved high score.
    public static int loadHighScore()
    {
        try
        {
            File file = new File(FILE_NAME);

            // If no score file exists, start at zero.
            if (!file.exists())
            {
                return 0;
            }

            BufferedReader reader =
                new BufferedReader(new FileReader(file));

            String savedScore = reader.readLine();
            reader.close();

            if (savedScore != null)
            {
                return Integer.parseInt(savedScore);
            }
        }
        catch (IOException e)
        {
            System.out.println("Could not load high score: "
                               + e.getMessage());
        }
        catch (NumberFormatException e)
        {
            System.out.println("Saved high score is invalid.");
        }

        return 0;
    }

    // Saves a new high score to the file.
    public static void saveHighScore(int score)
    {
        try
        {
            PrintWriter writer =
                new PrintWriter(new FileWriter(FILE_NAME));

            writer.println(score);
            writer.close();
        }
        catch (IOException e)
        {
            System.out.println("Could not save high score: "
                               + e.getMessage());
        }
    }

    // Checks whether the current score beats the record.
    public static int updateHighScore(int currentScore)
    {
        int highScore = loadHighScore();

        if (currentScore > highScore)
        {
            highScore = currentScore;
            saveHighScore(highScore);
        }

        return highScore;
    }
}