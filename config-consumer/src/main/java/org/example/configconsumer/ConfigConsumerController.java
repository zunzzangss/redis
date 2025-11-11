package org.example.configconsumer;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RequiredArgsConstructor
@RestController
@RequestMapping("/config")
public class ConfigConsumerController {
    private final ConfigLocalCache cache;

    @GetMapping("/{key}")
    public String getConfig(@PathVariable String key) {
        return cache.get(key);
    }
}
