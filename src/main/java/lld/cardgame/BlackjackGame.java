package lld.cardgame;

public class BlackjackGame {
    private final Deck deck;
    private final Hand playerHand;
    private final Hand dealerHand;

    public BlackjackGame() {
        this.deck = new Deck.Builder().standard52().build();
        this.deck.shuffle();
        this.playerHand = new Hand();
        this.dealerHand = new Hand();
    }

    public void deal() {
        playerHand.addCard(deck.deal());
        dealerHand.addCard(deck.deal());
        playerHand.addCard(deck.deal());
        dealerHand.addCard(deck.deal());

        playerHand.display("Player");
        System.out.println("Dealer shows: " + dealerHand.getCards().get(0) + " and [hidden]");
    }

    public void playerHit() {
        playerHand.addCard(deck.deal());
        playerHand.display("Player");
        if (playerHand.isBusted()) System.out.println("Player BUSTED!");
    }

    public void dealerPlay() {
        System.out.println("\n--- Dealer's turn ---");
        dealerHand.display("Dealer");
        while (dealerHand.getBlackjackValue() < 17) {
            dealerHand.addCard(deck.deal());
            dealerHand.display("Dealer");
        }
        if (dealerHand.isBusted()) System.out.println("Dealer BUSTED!");
    }

    public void determineWinner() {
        System.out.println("\n--- Result ---");
        playerHand.display("Player");
        dealerHand.display("Dealer");

        if (playerHand.isBusted()) { System.out.println("Dealer wins!"); return; }
        if (dealerHand.isBusted()) { System.out.println("Player wins!"); return; }

        int pv = playerHand.getBlackjackValue();
        int dv = dealerHand.getBlackjackValue();
        if (playerHand.isBlackjack() && !dealerHand.isBlackjack()) System.out.println("BLACKJACK! Player wins!");
        else if (pv > dv) System.out.println("Player wins!");
        else if (dv > pv) System.out.println("Dealer wins!");
        else System.out.println("Push (tie)!");
    }
}
