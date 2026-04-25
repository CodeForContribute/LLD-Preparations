package lld.urlshortener;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class URLShortenerService {
    private static final String BASE_URL = "https://short.ly/";

    private final Map<String, URLEntry> shortToEntry;
    private final Map<String, String> longToShort;
    private ShortCodeGenerationStrategy codeGenerationStrategy;

    public URLShortenerService(ShortCodeGenerationStrategy codeGenerationStrategy) {
        this.shortToEntry = new ConcurrentHashMap<>();
        this.longToShort = new ConcurrentHashMap<>();
        this.codeGenerationStrategy = codeGenerationStrategy;
    }

    /** Backwards-compatible singleton accessor with a sensible default. */
    public static URLShortenerService getInstance() {
        return SingletonHolder.INSTANCE;
    }

    private static final class SingletonHolder {
        private static final URLShortenerService INSTANCE =
                new URLShortenerService(new CounterBase62Strategy(100000));
    }

    /** Swap the generation strategy at runtime (e.g., tests, tenant-specific schemes). */
    public void setCodeGenerationStrategy(ShortCodeGenerationStrategy strategy) {
        this.codeGenerationStrategy = strategy;
    }

    public String shorten(String longUrl, String userId, int ttlDays) {
        if (longToShort.containsKey(longUrl)) {
            String existing = longToShort.get(longUrl);
            System.out.println("Already exists: " + BASE_URL + existing);
            return BASE_URL + existing;
        }
        String shortCode = codeGenerationStrategy.generateCode();
        storeEntry(shortCode, longUrl, userId, ttlDays);
        System.out.println("Shortened: " + longUrl + " -> " + BASE_URL + shortCode);
        return BASE_URL + shortCode;
    }

    /**
     * Custom alias (vanity URL). Fails if the alias is already taken.
     * Real systems also enforce reserved-word lists (e.g., "admin", "api").
     */
    public String shortenWithAlias(String longUrl, String alias, String userId, int ttlDays) {
        if (shortToEntry.containsKey(alias)) {
            throw new IllegalStateException("Alias '" + alias + "' is already taken");
        }
        if (longToShort.containsKey(longUrl)) {
            throw new IllegalStateException("URL already shortened as " + longToShort.get(longUrl));
        }
        storeEntry(alias, longUrl, userId, ttlDays);
        System.out.println("Vanity: " + longUrl + " -> " + BASE_URL + alias);
        return BASE_URL + alias;
    }

    private void storeEntry(String shortCode, String longUrl, String userId, int ttlDays) {
        URLEntry entry = new URLEntry(shortCode, longUrl, userId, ttlDays);
        shortToEntry.put(shortCode, entry);
        longToShort.put(longUrl, shortCode);
    }

    public String resolve(String shortUrl) {
        String shortCode = shortUrl.replace(BASE_URL, "");
        URLEntry entry = shortToEntry.get(shortCode);
        if (entry == null) {
            System.out.println("Not found: " + shortUrl);
            return null;
        }
        if (entry.isExpired()) {
            System.out.println("Link expired: " + shortUrl);
            shortToEntry.remove(shortCode);
            longToShort.remove(entry.getLongUrl());
            return null;
        }
        entry.incrementAccess();
        System.out.println("Resolved: " + shortUrl + " -> " + entry.getLongUrl()
                + " (hits: " + entry.getAccessCount() + ")");
        return entry.getLongUrl();
    }
}
