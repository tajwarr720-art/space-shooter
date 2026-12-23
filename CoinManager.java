
import java.io.*;

public class CoinManager
{
    // File that permanently stores the player's coins.
    private static final String FILE_NAME = "coins.txt";

    // Coins earned during the current game.
    private static int runCoins = 0;

    // Total coins saved in the player's wallet.
    private static int totalCoins = 0;

    // ==========================================
    // LOAD COINS
    // Loads the saved wallet when a new game starts.
    // ==========================================
    public static void loadCoins()
    {
        runCoins = 0;

        try
        {
            File file = new File(FILE_NAME);

            if (!file.exists())
            {
                totalCoins = 0;
                return;
            }

            BufferedReader reader =
                new BufferedReader(new FileReader(file));

            String savedCoins = reader.readLine();
            reader.close();

            if (savedCoins != null)
            {
                totalCoins = Integer.parseInt(savedCoins);
            }
            else
            {
                totalCoins = 0;
            }
        }
        catch (IOException e)
        {
            System.out.println("Could not load coins: "
                               + e.getMessage());
            totalCoins = 0;
        }
        catch (NumberFormatException e)
        {
            System.out.println("Invalid saved coin amount.");
            totalCoins = 0;
        }
    }

    // ==========================================
    // ADD COINS
    // Awards coins when an enemy is defeated.
    // ==========================================
    public static void addCoins(int amount)
    {
        if (amount <= 0)
        {
            return;
        }

        runCoins += amount;
        totalCoins += amount;

        saveCoins();
    }

    // ==========================================
    // PURCHASE SYSTEM
    // Deducts coins when the player buys an upgrade.
    // Throws a custom exception if funds are insufficient.
    // ==========================================
    public static void spendCoins(int amount)
        throws InsufficientCreditsException
    {
        // Reject invalid purchase amounts.
        if (amount <= 0)
        {
            throw new IllegalArgumentException(
                "Purchase amount must be greater than zero.");
        }

        // Check whether the wallet has enough coins.
        if (totalCoins < amount)
        {
            int shortage = amount - totalCoins;

            throw new InsufficientCreditsException(
                "You need " + shortage + " more coins!");
        }

        // Deduct the purchase price.
        totalCoins -= amount;

        // Immediately save the updated wallet.
        saveCoins();
    }

    // ==========================================
    // SAVE COINS
    // Saves the player's permanent wallet.
    // ==========================================
    private static void saveCoins()
    {
        try
        {
            PrintWriter writer =
                new PrintWriter(new FileWriter(FILE_NAME));

            writer.println(totalCoins);
            writer.close();
        }
        catch (IOException e)
        {
            System.out.println("Could not save coins: "
                               + e.getMessage());
        }
    }

    // Returns coins earned during this game.
    public static int getRunCoins()
    {
        return runCoins;
    }

    // Returns the player's permanent wallet.
    public static int getTotalCoins()
    {
        return totalCoins;
    }
}
