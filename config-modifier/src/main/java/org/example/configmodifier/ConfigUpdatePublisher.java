package org.example.configmodifier;

import lombok.RequiredArgsConstructor;
import org.example.configcommon.Config;
import org.example.configcommon.ConfigUpdateRequest;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.data.redis.listener.ChannelTopic;
import org.springframework.stereotype.Component;

@RequiredArgsConstructor
@Component
public class ConfigUpdatePublisher {
    private final RedisTemplate<String, Object> redisTemplate;
    private final ChannelTopic topic;

    public void update(Config config) {
        // 1) Redis에 설정 저장
        redisTemplate.opsForValue().set(config.getKey(), config.getValue());
        // 2) 설정 변경 이벤트 publish
        redisTemplate.convertAndSend(topic.getTopic(), new ConfigUpdateRequest(config.getKey(), config.getValue()));
        System.out.printf("🔔 Config updated: %s=%s%n", config.getKey(), config.getValue());
    }
}
