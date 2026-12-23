// ==========================================
// CUSTOM EXCEPTION
// Handles purchases when the player does not
// have enough coins in their wallet.
// ==========================================
public class InsufficientCreditsException extends Exception
{
    public InsufficientCreditsException(String message)
    {
        super(message);
    }
}