package org.example.configmodifier;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication(scanBasePackages = "org.example")
public class ConfigModifierApplication {

    public static void main(String[] args) {
        SpringApplication.run(ConfigModifierApplication.class, args);
    }

}
