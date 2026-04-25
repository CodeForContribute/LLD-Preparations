package lld.cardgame;

import java.util.ArrayList;
import java.util.List;

public class Hand {
    private final List<Card> cards = new ArrayList<>();

    public void addCard(Card card) { cards.add(card); }

    public int getBlackjackValue() {
        int total = 0;
        int aces = 0;
        for (Card card : cards) {
            if (card.getRank() == null) continue; // skip jokers
            total += card.getValue();
            if (card.getRank() == Rank.ACE) aces++;
        }
        // Reduce aces from 11 to 1 if busting
        while (total > 21 && aces > 0) {
            total -= 10;
            aces--;
        }
        return total;
    }

    public boolean isBusted() { return getBlackjackValue() > 21; }
    public boolean isBlackjack() { return cards.size() == 2 && getBlackjackValue() == 21; }

    public List<Card> getCards() { return cards; }

    public void display(String playerName) {
        System.out.print(playerName + "'s hand: ");
        cards.forEach(c -> System.out.print(c + ", "));
        System.out.println(" (value: " + getBlackjackValue() + ")");
    }
}
