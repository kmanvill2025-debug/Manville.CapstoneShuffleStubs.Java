public class Main
{
    public static void main(String[] args)
    {
        // Create original deck (from previous deliverable)
        Deck deck = new Deck();
        deck.createDeck();

        // Create shuffle object
        ShuffleDeck shuffleDeck = new ShuffleDeck();

        // Pass deck into shuffle class
        shuffleDeck.setDeck(deck.getCards());

        // Call shuffle method (not implemented yet)
        shuffleDeck.shuffleDeck();

        // Print deck (will still show original order for now)
        System.out.println(shuffleDeck.getDeck());
    }
}
