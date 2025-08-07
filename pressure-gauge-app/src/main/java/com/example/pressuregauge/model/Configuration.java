package com.example.pressuregauge.model;

public class Configuration {
    private int timer;
    private double pressure;
    private double tolerance;

    public Configuration() {
    }

    public int getTimer() {
        return timer;
    }

    public void setTimer(int timer) {
        this.timer = timer;
    }

    public double getPressure() {
        return pressure;
    }

    public void setPressure(double pressure) {
        this.pressure = pressure;
    }

    public double getTolerance() {
        return tolerance;
    }

    public void setTolerance(double tolerance) {
        this.tolerance = tolerance;
    }

    @Override
    public String toString() {
        return "Configuration{" +
                "timer=" + timer +
                ", pressure=" + pressure +
                ", tolerance=" + tolerance +
                '}';
    }
}
