# Design a Card Game (Blackjack)

## Interviewer Prompt

> "Design a card game framework, specifically Blackjack. There's a standard 52-card deck with 4 suits and 13 ranks. The deck can be shuffled and cards dealt. In Blackjack, each player tries to get as close to 21 as possible without going over. Aces can be worth 1 or 11. How would you design this so it could support other card games too?"

## Requirements to Clarify

1. **Deck**: Standard 52 cards? Configurable for different games?
2. **Shuffling**: Random shuffle?
3. **Blackjack rules**: Hit, stand, bust, dealer stands on 17?
4. **Ace handling**: Auto-choose 1 or 11 for best score?
5. **Multiple players**: How many? Against dealer?
6. **Betting**: Include betting system or just the game logic?
7. **Extensibility**: Should other card games be easy to add?

## Key Design Decisions

- How do you model **Suit and Rank**? (Enums with values)
- How do you **build the deck**? (Builder Pattern - configure which cards to include)
- How do you handle **Ace = 1 or 11**? (Count aces, adjust when over 21)
- How do you make the **framework extensible** for other card games?

## Patterns to Consider

- **Builder** - constructing decks with different configurations
- **Template Method** - game loop structure (deal, play, evaluate)

## Difficulty: Medium | Companies: Amazon, Goldman Sachs, Microsoft

---
*Try to design the classes, relationships, and key methods before looking at the solution code.*
