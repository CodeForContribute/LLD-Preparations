package lld.designpatterns.singleton;

import java.util.HashMap;
import java.util.Map;

/*
 * APPROACH 4: ENUM SINGLETON (Joshua Bloch's recommendation)
 *
 * Pros: Thread-safe, serialization-safe, reflection-proof, simplest
 * Cons: Can't extend other classes, always eager
 * Use when: You want bulletproof singleton
 */
public enum ConfigManager {
    INSTANCE;

    private final Map<String, String> properties = new HashMap<>();

    public void setProperty(String key, String value) {
        properties.put(key, value);
    }

    public String getProperty(String key) {
        return properties.get(key);
    }
}
