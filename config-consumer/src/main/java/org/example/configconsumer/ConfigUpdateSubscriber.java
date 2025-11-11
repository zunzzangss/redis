package org.example.configconsumer;

import org.example.configcommon.ConfigUpdateRequest;
import org.springframework.data.redis.connection.Message;
import org.springframework.data.redis.connection.MessageListener;
import org.springframework.data.redis.serializer.GenericJackson2JsonRedisSerializer;
import org.springframework.stereotype.Component;

@Component
public class ConfigUpdateSubscriber implements MessageListener {
    private final ConfigLocalCache localCache;
    private final GenericJackson2JsonRedisSerializer serializer = new GenericJackson2JsonRedisSerializer();

    public ConfigUpdateSubscriber(ConfigLocalCache localCache) {
        this.localCache = localCache;
    }

    @Override
    public void onMessage(Message message, byte[] pattern) {
        ConfigUpdateRequest event = (ConfigUpdateRequest) serializer.deserialize(message.getBody());
        localCache.put(event.getKey(), event.getValue());
        System.out.printf("📩 Received config update: %s=%s%n", event.getKey(), event.getValue());
    }
}
