# Design a URL Shortener

## Interviewer Prompt

> "Design a URL shortener like bit.ly or TinyURL. Given a long URL, generate a short unique URL. When someone visits the short URL, redirect them to the original long URL. The short URL should be as short as possible. How would you design this?"

## Requirements to Clarify

1. **Short URL format**: How short? 6-7 characters? What characters? (Base62: a-z, A-Z, 0-9)
2. **Uniqueness**: Same long URL always gives same short URL? Or different each time?
3. **Collision**: What if two URLs hash to the same short code?
4. **Expiry**: Do short URLs expire?
5. **Custom aliases**: Can users choose their own short code?
6. **Analytics**: Track click count, referrer, geolocation?
7. **Scale**: How many URLs per day?

## Key Design Decisions

- How do you **generate the short code**? (Counter-based with Base62 encoding)
- Why **Base62**? (62 chars: a-z, A-Z, 0-9 -> 62^6 = 56 billion combinations)
- **Counter vs Hash**: Counter guarantees uniqueness, hash may collide
- How do you **store** the mapping? (HashMap for demo, database in production)

## The Math

- 6 chars in Base62 = 62^6 = ~56.8 billion unique URLs
- 7 chars = 62^7 = ~3.5 trillion unique URLs
- At 1000 URLs/sec, 6 chars lasts ~1,800 years

## Difficulty: Medium | Companies: Google, Amazon, Microsoft

---
*Try to design the classes, relationships, and key methods before looking at the solution code.*
