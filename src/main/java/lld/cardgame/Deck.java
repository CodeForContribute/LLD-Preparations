package lld.cardgame;

import java.util.*;

public class Deck {
    private final List<Card> cards;

    private Deck(List<Card> cards) {
        this.cards = cards;
    }

    public void shuffle() { Collections.shuffle(cards); }

    public Card deal() {
        if (cards.isEmpty()) throw new IllegalStateException("Deck is empty");
        return cards.remove(cards.size() - 1);
    }

    public int remaining() { return cards.size(); }

    /**
     * BUILDER PATTERN: construct different types of decks.
     */
    public static class Builder {
        private final List<Card> cards = new ArrayList<>();

        public Builder standard52() {
            cards.clear();
            for (Suit suit : Suit.values()) {
                for (Rank rank : Rank.values()) {
                    cards.add(new Card(suit, rank));
                }
            }
            return this;
        }

        public Builder withJokers(int count) {
            // Jokers represented as null suit
            for (int i = 0; i < count; i++) {
                cards.add(new Card(null, null)); // Joker
            }
            return this;
        }

        public Builder removeRank(Rank rank) {
            cards.removeIf(c -> c.getRank() == rank);
            return this;
        }

        public Builder onlySuit(Suit suit) {
            cards.removeIf(c -> c.getSuit() != suit);
            return this;
        }

        public Deck build() {
            return new Deck(new ArrayList<>(cards));
        }
    }
}
