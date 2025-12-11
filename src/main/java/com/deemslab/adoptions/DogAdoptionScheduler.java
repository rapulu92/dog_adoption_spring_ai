package com.deemslab.adoptions;

import org.springframework.ai.tool.annotation.Tool;
import org.springframework.stereotype.Component;

import java.time.Duration;
import java.time.Instant;




@Component
public class DogAdoptionScheduler {

    // Scheduler methods will be implemented here in the future
    // this demonstrates Local tool calling with spring ai

    @Tool(description = "schedule an appointment to pickup or adopt a " +
            "dog from the Pooch Palace location")
    String schedule(int dogId, String dogName) {
        System.out.println("Scheduling adoption for dog " + dogName);
        return Instant
                .now()
                .plus(Duration.ofDays(3))
                .toString();
    }
}
