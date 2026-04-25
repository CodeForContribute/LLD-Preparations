# Design Stack Overflow

## Interviewer Prompt

> "Design a simplified Stack Overflow. Users can post questions, answer questions, and comment on both. Users can upvote or downvote questions and answers. Users earn reputation points from upvotes. Questions can be tagged. How would you design this?"

## Requirements to Clarify

1. **Voting**: Who can vote? One vote per user per item? Change vote?
2. **Reputation**: How much per upvote? Downvote costs reputation?
3. **Accepted answer**: Can the question asker mark one answer as accepted?
4. **Tags**: Multiple tags per question? Tag-based search?
5. **Comments**: On questions AND answers?
6. **Search**: By title? By tag? Full-text?
7. **Editing**: Can users edit their questions/answers?

## Key Design Decisions

- How do you prevent **duplicate votes** from the same user? (Set of voter IDs)
- How do you calculate **reputation**? (Sum of upvotes across all posts)
- How do you model the **hierarchy**? (Question -> Answers -> Comments)
- How do you handle **upvote/downvote** on different content types? (Abstract Votable class)

## Patterns to Consider

- **Template Method / Abstract class** - Votable base for Questions and Answers
- **Observer** - notify question asker when new answer is posted

## Difficulty: Medium | Companies: Amazon, Microsoft, Google

---
*Try to design the classes, relationships, and key methods before looking at the solution code.*
