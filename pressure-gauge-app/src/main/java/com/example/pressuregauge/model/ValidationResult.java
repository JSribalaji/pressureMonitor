package com.example.pressuregauge.model;

import java.time.LocalDateTime;

public class ValidationResult {
    private double setPressure;
    private double actualPressure;
    private double tolerance;
    private boolean success;
    private LocalDateTime timestamp;

    public ValidationResult() {
    }

    public double getSetPressure() {
        return setPressure;
    }

    public void setSetPressure(double setPressure) {
        this.setPressure = setPressure;
    }

    public double getActualPressure() {
        return actualPressure;
    }

    public void setActualPressure(double actualPressure) {
        this.actualPressure = actualPressure;
    }

    public double getTolerance() {
        return tolerance;
    }

    public void setTolerance(double tolerance) {
        this.tolerance = tolerance;
    }

    public boolean isSuccess() {
        return success;
    }

    public void setSuccess(boolean success) {
        this.success = success;
    }

    public LocalDateTime getTimestamp() {
        return timestamp;
    }

    public void setTimestamp(LocalDateTime timestamp) {
        this.timestamp = timestamp;
    }

    @Override
    public String toString() {
        return "ValidationResult{" +
                "setPressure=" + setPressure +
                ", actualPressure=" + actualPressure +
                ", tolerance=" + tolerance +
                ", success=" + success +
                ", timestamp=" + timestamp +
                '}';
    }
}
