# Design a Notification Service

## Interviewer Prompt

> "Design a notification service. The system sends notifications through multiple channels - email, SMS, and push notifications. We want to be able to add features like logging, retrying on failure, and rate limiting to any notification channel without modifying the channel code. How would you design this to be extensible?"

## Requirements to Clarify

1. **Channels**: Email, SMS, Push - more in the future?
2. **Priority**: High, Medium, Low - affects delivery strategy?
3. **Cross-cutting concerns**: Logging, retry, rate limiting - how to add?
4. **Template**: Notification templates? Personalization?
5. **Batching**: Send individual or batch notifications?
6. **Delivery guarantees**: At-most-once? At-least-once? Exactly-once?
7. **User preferences**: Users choose which channels they want?

## Key Design Decisions

- How do you add **logging, retry, rate limiting** without modifying senders? (Decorator Pattern)
- How do you support **multiple channels**? (Common interface)
- How do you **compose** decorators? (Wrap one inside another)
- How do you route to the **right channel**?

## Patterns to Consider

- **Decorator** - add logging, retry, rate limiting as wrappers
- **Strategy** - different sending strategies per channel
- **Factory** - create the right sender for a channel

## Difficulty: Medium | Companies: Amazon, Google, Uber

---
*Try to design the classes, relationships, and key methods before looking at the solution code.*
