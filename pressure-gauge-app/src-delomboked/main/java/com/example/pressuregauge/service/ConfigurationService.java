package com.example.pressuregauge.service;

import com.example.pressuregauge.model.Configuration;
import org.springframework.stereotype.Service;

@Service
public class ConfigurationService {

    private final Configuration configuration = new Configuration();

    public ConfigurationService() {
        // Set default values
        configuration.setTimer(60); // 60 seconds
        configuration.setPressure(100.0); // 100 psi
        configuration.setTolerance(5.0); // 5 psi
    }

    public Configuration getConfiguration() {
        return configuration;
    }

    public void updateConfiguration(Configuration newConfiguration) {
        this.configuration.setTimer(newConfiguration.getTimer());
        this.configuration.setPressure(newConfiguration.getPressure());
        this.configuration.setTolerance(newConfiguration.getTolerance());
    }

    public void resetConfiguration() {
        // Reset to default values
        configuration.setTimer(60);
        configuration.setPressure(100.0);
        configuration.setTolerance(5.0);
    }
}
