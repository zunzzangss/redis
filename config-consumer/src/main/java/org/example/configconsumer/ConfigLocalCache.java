package org.example.configconsumer;

import org.springframework.stereotype.Component;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@Component
public class ConfigLocalCache {
    private final Map<String, String> cache = new ConcurrentHashMap<>();

    public void put(String key, String value) {
        cache.put(key, value);
        System.out.printf("🧠 LocalCache Updated: %s=%s%n", key, value);
    }

    public String get(String key) {
        return cache.get(key);
    }
}
