package com.smarthome.domain.devices.heatingsystem;

public class LegacyHeatingSystem {

    private boolean isTurnedOn;

    public LegacyHeatingSystem(boolean isTurnedOn) {
        this.isTurnedOn = isTurnedOn;
    }

    public void operate(boolean state) {
        isTurnedOn = state;
    }

    public boolean isTurnedOn() {
        return isTurnedOn;
    }
}