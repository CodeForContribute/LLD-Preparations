package lld.urlshortener;

/**
 * URL SHORTENER - Asked by: Microsoft, Google, Uber, Amazon
 *
 * APPROACH:
 * 1. Auto-incrementing counter -> Base62 encode to get short code
 * 2. Two maps: shortCode->URLEntry and longUrl->shortCode (bidirectional)
 * 3. Base62 encoding: [0-9a-zA-Z] gives 62^6 = ~56 billion unique codes with 6 chars
 * 4. Optional TTL (time-to-live) for link expiration
 * 5. Access counting for analytics
 *
 * KEY DESIGN DECISIONS:
 * - Counter-based (not hash-based): guarantees unique codes, no collisions
 * - Base62 over Base64: URL-safe characters only (no +, /, =)
 * - Deduplication: same long URL returns same short URL
 * - Expiration check on resolve (lazy cleanup)
 *
 * ALTERNATIVES:
 * - MD5/SHA hash of URL (first 6-7 chars): risk of collision, need collision handling
 * - Random string: need uniqueness check, retry on collision
 * - Counter + Base62: simple, guaranteed unique (our approach)
 *
 * DESIGN PATTERNS:
 * - Singleton: one shared URLShortenerService instance
 * - Strategy: pluggable short-code generation algorithm
 */
public class Demo {
    public static void main(String[] args) {
        URLShortenerService service = URLShortenerService.getInstance();

        String short1 = service.shorten("https://www.example.com/very/long/path/to/page", "user1", 30);
        String short2 = service.shorten("https://www.google.com/search?q=java+design+patterns", "user1", 0);
        String short3 = service.shorten("https://www.example.com/very/long/path/to/page", "user2", 30); // duplicate

        System.out.println("\n--- Resolving ---");
        service.resolve(short1);
        service.resolve(short1); // second hit
        service.resolve(short2);
        service.resolve("https://short.ly/invalid"); // not found

        System.out.println("\n--- Base62 demo ---");
        System.out.println("100000 -> " + Base62Encoder.encode(100000));
        System.out.println("Back -> " + Base62Encoder.decode(Base62Encoder.encode(100000)));

        System.out.println("\n--- Vanity alias ---");
        String vanity = service.shortenWithAlias(
                "https://careers.example.com/lld-interview", "lld-prep", "user1", 0);
        service.resolve(vanity);
        try {
            service.shortenWithAlias("https://other.example.com", "lld-prep", "user1", 0);
        } catch (IllegalStateException e) {
            System.out.println("Rejected duplicate alias: " + e.getMessage());
        }
    }
}
