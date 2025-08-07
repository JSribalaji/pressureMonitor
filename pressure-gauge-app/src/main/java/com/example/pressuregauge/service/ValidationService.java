package com.example.pressuregauge.service;

import com.example.pressuregauge.model.ValidationResult;
import com.example.pressuregauge.model.ValidationState;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

@Service
public class ValidationService {

    private final ConfigurationService configurationService;
    private final PressureReaderService pressureReaderService;

    private ValidationState state = ValidationState.IDLE;
    private AtomicInteger timerCountdown;
    private double currentPressure;
    private ValidationResult lastResult;
    private ScheduledExecutorService scheduler;

    public ValidationService(ConfigurationService configurationService, PressureReaderService pressureReaderService) {
        this.configurationService = configurationService;
        this.pressureReaderService = pressureReaderService;
    }

    public void start() {
        if (state == ValidationState.IDLE || state == ValidationState.STOPPED || state == ValidationState.FINISHED) {
            state = ValidationState.RUNNING;
            int timerValue = configurationService.getConfiguration().getTimer();
            timerCountdown = new AtomicInteger(timerValue);
            scheduler = Executors.newSingleThreadScheduledExecutor();

            scheduler.scheduleAtFixedRate(() -> {
                currentPressure = pressureReaderService.getCurrentPressure();
                int remaining = timerCountdown.decrementAndGet();
                if (remaining <= 0) {
                    finish();
                }
            }, 0, 1, TimeUnit.SECONDS);
        }
    }

    public void stop() {
        if (state == ValidationState.RUNNING) {
            state = ValidationState.STOPPED;
            if (scheduler != null && !scheduler.isShutdown()) {
                scheduler.shutdownNow();
            }
        }
    }

    public void reset() {
        stop();
        state = ValidationState.IDLE;
        timerCountdown = null;
        currentPressure = 0;
        lastResult = null;
    }

    private void finish() {
        stop();
        state = ValidationState.FINISHED;
        double setPressure = configurationService.getConfiguration().getPressure();
        double tolerance = configurationService.getConfiguration().getTolerance();
        double diff = Math.abs(setPressure - currentPressure);

        lastResult = new ValidationResult();
        lastResult.setSetPressure(setPressure);
        lastResult.setActualPressure(currentPressure);
        lastResult.setTolerance(tolerance);
        lastResult.setSuccess(diff <= tolerance);
        lastResult.setTimestamp(LocalDateTime.now());
    }

    public ValidationState getState() {
        return state;
    }

    public int getTimerCountdown() {
        return timerCountdown != null ? timerCountdown.get() : 0;
    }

    public double getCurrentPressure() {
        return currentPressure;
    }

    public ValidationResult getLastResult() {
        return lastResult;
    }

    public double getSetPressure() {
        return configurationService.getConfiguration().getPressure();
    }
}
