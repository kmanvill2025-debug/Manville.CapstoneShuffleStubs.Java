import java.util.ArrayList;

public class ShuffleDeck
{
    private ArrayList<Card> cards;

    public ShuffleDeck()
    {
        cards = new ArrayList<Card>();
    }

    // This method will receive or access the existing deck
    public void setDeck(ArrayList<Card> inputDeck)
    {
        cards = inputDeck;
    }

    // Stub method to shuffle the deck
    public void shuffleDeck()
    {
        // This method will randomize the order of cards in the deck

        // Future logic idea:
        // - Use a random number generator
        // - Swap cards at random positions
        // OR
        // - Use Collections.shuffle(cards);
    }

    // Method to return shuffled deck
    public ArrayList<Card> getDeck()
    {
        return cards;
    }
}
