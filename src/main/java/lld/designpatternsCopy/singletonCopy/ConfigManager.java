package lld.designpatternsCopy.singletonCopy;

import java.util.HashMap;
import java.util.Map;

/*
 * Approach 4: ENUM Singleton  - Joshua Bloch's recommendation
 *
 * Pros : Thread-safe, serialization-safe, reflection-proof, simplest.
 * Cons: Can't extend other classes, always eager
 * Use When: u want bulletproof singleton
 *
 * */
public enum ConfigManager {
    INSTANCE;
    private final Map<String, String> properties = new HashMap<>();

    public void setProperty(String key, String value) { properties.put(key, value);}
    public String getProperty(String key) { return properties.get(key); }
}
