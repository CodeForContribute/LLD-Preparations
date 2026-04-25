package lld.cardgame;

/**
 * DECK OF CARDS / BLACKJACK - Asked by: Amazon, Microsoft, Goldman Sachs
 *
 * APPROACH:
 * 1. Card = Suit + Rank (both enums), immutable
 * 2. Deck built via BUILDER PATTERN - configure which cards to include
 * 3. Hand calculates Blackjack value with Ace logic (11 or 1)
 * 4. BlackjackGame orchestrates deal, hit, dealer play, winner determination
 *
 * KEY DESIGN DECISIONS:
 * - Builder pattern for Deck: standard52(), withJokers(), removeRank(), onlySuit()
 * - Composable: new Deck.Builder().standard52().removeRank(TWO).build()
 * - Rank enum holds face value (10 for J/Q/K, 11 for Ace)
 * - Hand.getBlackjackValue() handles soft/hard Ace automatically
 * - Deck deals from end of list: O(1) removal
 *
 * DEMONSTRATES: Builder Pattern (the key creational pattern!)
 *
 * DESIGN PATTERNS: Builder (deck), Strategy (game rules), Template Method
 */
public class Demo {
    public static void main(String[] args) {
        System.out.println("=== Builder Pattern Demo ===");
        Deck standard = new Deck.Builder().standard52().build();
        System.out.println("Standard deck: " + standard.remaining() + " cards");

        Deck custom = new Deck.Builder().standard52().removeRank(Rank.TWO).removeRank(Rank.THREE).build();
        System.out.println("Custom deck (no 2s or 3s): " + custom.remaining() + " cards");

        Deck spadesOnly = new Deck.Builder().standard52().onlySuit(Suit.SPADES).build();
        System.out.println("Spades only: " + spadesOnly.remaining() + " cards");

        System.out.println("\n=== Blackjack Game ===");
        BlackjackGame game = new BlackjackGame();
        game.deal();

        // Player hits once
        System.out.println("\nPlayer hits:");
        game.playerHit();

        // Dealer plays
        game.dealerPlay();

        // Determine winner
        game.determineWinner();
    }
}
