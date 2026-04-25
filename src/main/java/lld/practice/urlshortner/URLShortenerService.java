package lld.practice.urlshortner;


import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicLong;

public class URLShortenerService {
    private static final String BASE_URL = "https://short.ly/";
    private final Map<String, URLEntry> shortToEntry;
    private final Map<String, String> longToShort;
    private static URLShortenerService instance;
    private final ShortCodeGenerationStrategy shortCodeGenerationStrategy;

    private URLShortenerService(ShortCodeGenerationStrategy shortCodeGenerationStrategy) {
        this.shortToEntry = new HashMap<>();
        this.longToShort = new HashMap<>();
        this.shortCodeGenerationStrategy = shortCodeGenerationStrategy;
    }

    public synchronized String shorten(String longUrl, String userId, int ttlDays) {
        // if already shortened, return existing shortUrl
        if (longToShort.containsKey(longUrl)) {
            String existing = longToShort.get(longUrl);
            System.out.println("Already exists: " + BASE_URL + existing);
            return BASE_URL + existing;
        }

        String shortCode = shortCodeGenerationStrategy.generateCode();
        URLEntry entry = new URLEntry(shortCode, longUrl, userId, ttlDays);
        shortToEntry.put(shortCode, entry);
        longToShort.put(longUrl, shortCode);
        System.out.println("Shortened: " + longUrl + " -> " + BASE_URL + shortCode);
        return BASE_URL + shortCode;
    }

    public synchronized  String resolve(String shortUrl) {
        // get the shortCode from shortUrl
        // find the URLEntry from map
        // check if it got expired or not ? - if yes, remove from both maps
        // else increment the count of times it got accessed.
        String shortCode = shortUrl.replace(BASE_URL, "");
        URLEntry urlEntry = shortToEntry.get(shortCode);
        if (urlEntry == null) {
            System.out.println("Not found: " + shortUrl);
            return null;
        }
        if (urlEntry.isExpired()) {
            System.out.println("Link expired: " + shortUrl);
            shortToEntry.remove(shortCode);
            longToShort.remove(urlEntry.getLongUrl());
            return null;
        }
        urlEntry.incrementAccess();
        System.out.println("Resolved: " + shortUrl + " -> " + urlEntry.getLongUrl()
                + " (hits: " + urlEntry.getAccessCount() + ")");
        return urlEntry.getLongUrl();
    }

    public static URLShortenerService getInstance() {
        // return instance without blocking thread everytime,
        // the thread wants to get the instance value.
        if (instance == null) {
            synchronized (URLShortenerService.class) {
                // now don't create instance by another thread if it is already created.
                if (instance == null) {
                    instance = new URLShortenerService(new CounterBase62Strategy(new AtomicLong(100000)));
                }
            }
        }
        return instance;
    }
}
