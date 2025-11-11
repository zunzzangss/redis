package org.example.configmodifier;

import org.example.configcommon.Config;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/config")
public class ConfigModifierController {
    private final ConfigUpdatePublisher publisher;

    public ConfigModifierController(ConfigUpdatePublisher publisher) {
        this.publisher = publisher;
    }

    @PostMapping
    public void updateConfig(@RequestBody Config config) {
        publisher.update(config);
    }
}
