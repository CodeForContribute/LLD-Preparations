package lld.practice.urlshortner;

import lld.urlshortener.Base62Encoder;

/*
 * URL SHORTENER - Asked by: Microsoft, Google, Uber, Amazon
 * Approach :
 *   1. Auto-incrementing counter -> Base62 encode to get short code
 *   2. Two maps -> shortCode -> UrlEntry( ttl, longurl, who created etc), longUrl -> shortCode ( bidirectional)
 *   3. Base62Encoding - [0-9a-zA-Z] gives ~ 56Billion unique codes with 6 chars
 *   4. Optional - TTL ( time-to-live) for link expiration
 *   5. Accessing counting for analytics
 *
 * KEY design decisions
 *   - Counter based ( not hashed based) : guarantees unique codes, no collisions.
 *   - Base62 over Base64: URL-sage chars only.
 *   - Deduplication: same long URL returns same short URL.
 *   - Expiration check on resolve ( lazy cleanup).
 *  * ALTERNATIVES:
 * - MD5/SHA hash of URL (first 6-7 chars): risk of collision, need collision handling
 * - Random string: need uniqueness check, retry on collision
 * - Counter + Base62: simple, guaranteed unique (our approach)
 *
 * DESIGN PATTERNS:
 * - Singleton: one shared URLShortenerService instance
 * - Strategy: pluggable short-code generation algorithm
 *
 * */
public class Demo {
    public static void main(String[] args) {
        URLShortenerService service = URLShortenerService.getInstance();
        String short1 = service.shorten("https://www.example.com/very/long/path/to/page", "user1", 30);
        String short2 = service.shorten("https://www.google.com/search?q=java+design+patterns", "user1", 0);
        String short3 = service.shorten("https://www.example.com/very/long/path/to/page", "user2", 30); // duplicate

        System.out.println("\n ---- Resolving ---");
        service.resolve(short1);
        service.resolve(short1); // second hit
        service.resolve(short2);
        service.resolve("https://short.ly/invalid"); // not found
        System.out.println("\n--- Base62 demo ---");
        System.out.println("100000 -> " + Base62Encoder.encode(100000));
        System.out.println("Back -> " + Base62Encoder.decode(Base62Encoder.encode(100000)));

    }
}
