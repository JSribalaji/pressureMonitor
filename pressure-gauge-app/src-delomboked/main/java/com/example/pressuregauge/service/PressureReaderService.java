package com.example.pressuregauge.service;

import org.springframework.stereotype.Service;

import java.util.Random;

@Service
public class PressureReaderService {

    private final ConfigurationService configurationService;
    private final Random random = new Random();

    public PressureReaderService(ConfigurationService configurationService) {
        this.configurationService = configurationService;
    }

    public double getCurrentPressure() {
        // Simulate a pressure reading that is close to the set pressure
        double setPressure = configurationService.getConfiguration().getPressure();
        double tolerance = configurationService.getConfiguration().getTolerance();

        // Generate a random deviation within +/- tolerance
        double deviation = (random.nextDouble() * 2 - 1) * tolerance;

        // Add a chance for the pressure to be outside the tolerance
        if (random.nextDouble() < 0.1) { // 10% chance to be outside tolerance
            deviation = (random.nextDouble() * 2 - 1) * tolerance * 1.5;
        }

        return setPressure + deviation;
    }
}
