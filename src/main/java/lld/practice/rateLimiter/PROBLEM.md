# Design a Rate Limiter

## Interviewer Prompt

> "Design a rate limiter. Given an API, limit the number of requests a client can make within a time window. For example, max 100 requests per minute per user. If a client exceeds the limit, reject the request. What algorithms would you use and how would you implement them?"

## Requirements to Clarify

1. **Granularity**: Per user? Per API key? Per IP?
2. **Window type**: Fixed window? Sliding window? Token bucket?
3. **Limits**: Configurable per API endpoint?
4. **Response**: Return 429 Too Many Requests? Include retry-after header?
5. **Distributed**: Single server or distributed rate limiting?
6. **Burst**: Allow short bursts above the rate? (Token Bucket does this)

## Key Design Decisions

- **Token Bucket** vs **Sliding Window** - what are the trade-offs?
  - Token Bucket: allows bursts, smooth rate over time
  - Sliding Window: strict count within any window
- How do you make the rate limiter **pluggable** for different algorithms? (Strategy Pattern)
- How do you handle **distributed** rate limiting? (Redis-based)
- How do you make it **thread-safe**?

## Patterns to Consider

- **Strategy** - different rate limiting algorithms
- **Singleton** - global rate limiter instance

## Difficulty: Medium | Companies: Uber, Amazon, Stripe

---
*Try to design the classes, relationships, and key methods before looking at the solution code.*
