package com.example.pressuregauge;

import com.example.pressuregauge.service.MacAddressService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class PressureGaugeApplication implements CommandLineRunner {

    private final MacAddressService macAddressService;

    public PressureGaugeApplication(MacAddressService macAddressService) {
        this.macAddressService = macAddressService;
    }

    public static void main(String[] args) {
        SpringApplication.run(PressureGaugeApplication.class, args);
    }

    @Override
    public void run(String... args) throws Exception {
        macAddressService.validateMacAddress();
    }
}
